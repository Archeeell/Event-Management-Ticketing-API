package service;

import model.Event;
import model.Venue;
import repository.EventRepository;
import repository.VenueRepository;
import java.util.List;

public class EventService {
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    public EventService() {
        this.eventRepository = new EventRepository();
        this.venueRepository = new VenueRepository();
    }

    public Venue createVenue(String id, String name, String address, int maxCapacity) {
        Venue venue = new Venue(id, name, address, maxCapacity);
        try {
            venueRepository.create(venue);
        } catch (Exception e) {
            System.out.println("Eror saat insert venue: " + e.getMessage());
        }
        return venue;
    }

    public Event createEvent(Event event) {
        try {

            eventRepository.create(event);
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
            return venueRepository.findById(id);
        } catch (Exception e) {
            return null;
        }
    }
}
