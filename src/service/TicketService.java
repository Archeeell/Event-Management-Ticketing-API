package service;

import exception.EventNotFoundException;
import exception.RefundNotAllowedException;
import model.Event;
import model.Refundable;
import model.Ticket;
import repository.EventRepository;
import repository.TicketRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class TicketService {

    private final TicketRepository ticketRepository =
            new TicketRepository();

    private final EventRepository eventRepository =
            new EventRepository();

    public Ticket createTicket(Ticket ticket)
            throws SQLException {

        return ticketRepository.create(ticket);
    }

    public Ticket getTicketById(String id)
            throws SQLException {

        return ticketRepository.findById(id);
    }

    public List<Ticket> getAllTickets()
            throws SQLException {

        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByUser(String userId)
            throws SQLException {

        return ticketRepository.findByUserId(userId);
    }

    public List<Ticket> getTicketsByEvent(String eventId)
            throws SQLException {

        return ticketRepository.findByEventId(eventId);
    }

    public Ticket purchaseTicket(
            Ticket ticket
    ) throws SQLException, EventNotFoundException {

        Event event =
                eventRepository.findById(ticket.getEventId());

        if (event == null) {
            throw new EventNotFoundException(
                    "Event tidak ditemukan"
            );
        }

        double unitPrice =
                event.calculateTicketPrice(
                        ticket.getCategory()
                );

        ticket.setUnitPrice(unitPrice);

        ticket.setTotalPrice(
                unitPrice * ticket.getQuantity()
        );

        ticket.setStatus("ACTIVE");

        return ticketRepository.create(ticket);
    }

    public Ticket refundTicket(String ticketId)
            throws Exception {

        Ticket ticket =
                ticketRepository.findById(ticketId);

        if (ticket == null) {
            return null;
        }

        if ("REFUNDED".equalsIgnoreCase(
                ticket.getStatus())) {

            throw new RefundNotAllowedException(
                    "Tiket sudah direfund"
            );
        }

        Event event =
                eventRepository.findById(
                        ticket.getEventId()
                );

        if (event == null) {
            throw new EventNotFoundException(
                    "Event tidak ditemukan"
            );
        }

        if (!(event instanceof Refundable)) {
            throw new RefundNotAllowedException(
                    "Event tidak mendukung refund"
            );
        }

        Refundable refundable =
                (Refundable) event;

        LocalDate today = LocalDate.now();

        LocalDate eventDate =
                LocalDate.parse(event.getDate());

        long daysBeforeEvent =
                ChronoUnit.DAYS.between(
                        today,
                        eventDate
                );

        if (daysBeforeEvent < 0) {
            throw new RefundNotAllowedException(
                    "Event sudah berlangsung"
            );
        }

        double percentage =
                refundable.calculateRefund(
                        (int) daysBeforeEvent
                );

        if (percentage <= 0) {
            throw new RefundNotAllowedException(
                    "Refund tidak diizinkan"
            );
        }

        double refundAmount =
                ticket.getTotalPrice()
                        * percentage;

        ticket.setRefundAmount(refundAmount);
        ticket.setStatus("REFUNDED");

        return ticketRepository.update(ticket);
    }
}
