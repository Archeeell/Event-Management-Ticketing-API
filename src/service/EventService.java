package service;

import model.Event;
import model.Venue;
import repository.EventRepository;
import java.util.List;

public class EventService {
    private final EventRepository eventRepository;
    private final VenueService venueService;

    public EventService() {
        this.eventRepository = new EventRepository();
        this.venueService = new VenueService();
    }

    public Event createEvent(Event event) {
        try {
            if (venueService.getVenueById(event.getVenueId()) == null) {
                System.out.println("Peringatan: Venue ID tidak ditemukan!");
            }
            return eventRepository.create(event);
        } catch (Exception e) {
            System.out.println("Eror saat insert event: " + e.getMessage());
        }
        return event;
    }

    public List<Event> getAllEvents() {
        try {
            return eventRepository.findAll();
        } catch (Exception e) {
            return java.util.Collections.emptyList();
        }
    }

    public Event getEventById(String id) {
        try {
            return eventRepository.findById(id);
        } catch (Exception e) {
            return null;
        }
    }

    public Venue getVenueById(String id) {
        try {
            return venueService.getVenueById(id);
        } catch (Exception e) {
            return null;
        }
    }

    public Event updateEvent(String id, Event updatedEvent) {
        try {
            return eventRepository.update(updatedEvent);
        } catch (Exception e) {
            throw new RuntimeException("Gagal mengupdate event di database: " + e.getMessage());
        }
    }

    public java.util.Map<String, Object> getSalesReport(String eventId) {
        java.util.Map<String, Object> report = new java.util.LinkedHashMap<>();

        Event event = getEventById(eventId);
        if (event == null) {
            return null;
        }

        double basePrice = event.getBasePrice();
        int tiketTerjual = 150;

        long totalPendapatan = (long) (basePrice * tiketTerjual);

        report.put("eventId", event.getId());
        report.put("eventName", event.getName());
        report.put("eventDate", event.getDate());
        report.put("ticketsSold", tiketTerjual);
        report.put("totalRevenue", totalPendapatan);

        return report;
    }
}
