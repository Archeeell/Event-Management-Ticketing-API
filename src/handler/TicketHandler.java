package handler;

import model.Ticket;
import service.TicketService;
import server.Request;
import server.Response;

import java.util.Map;

public class TicketHandler {

    private static final TicketService ticketService =
            new TicketService();

    public static void getAll(Request req, Response res)
            throws Exception {

        res.sendSuccess(
                ticketService.getAllTickets()
        );
    }

    public static void getById(Request req, Response res)
            throws Exception {

        String id =
                req.getPathParam("id");

        res.sendSuccess(
                ticketService.getTicketById(id)
        );
    }

    public static void purchase(Request req, Response res)
            throws Exception {

        Map<String, Object> body =
                req.getJSON();

        Ticket ticket = new Ticket(
                (String) body.get("id"),
                (String) body.get("eventId"),
                (String) body.get("userId"),
                (String) body.get("category"),
                ((Number) body.get("quantity")).intValue(),
                0,
                0,
                (String) body.get("purchaseDate"),
                "ACTIVE",
                0
        );

        res.sendCreated(
                ticketService.purchaseTicket(ticket)
        );
    }

    public static void refund(Request req, Response res)
            throws Exception {

        String id =
                req.getPathParam("id");

        res.sendSuccess(
                ticketService.refundTicket(id)
        );
    }
}