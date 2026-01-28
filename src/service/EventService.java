package service;

import exception.EventNotFoundException;
import model.Event;
import repository.EventRepository;

import java.sql.SQLException;
import java.util.List;

public class EventService {

    private final EventRepository eventRepository = new EventRepository();

    public Event createEvent(Event event) throws SQLException {
        return eventRepository.create(event);
    }

    public Event getEventById(String id)
            throws SQLException, EventNotFoundException {

        Event event = eventRepository.findById(id);

        if (event == null) {
            throw new EventNotFoundException(
                    "Event dengan ID " + id + " tidak ditemukan"
            );
        }

        return event;
    }

    public List<Event> getAllEvents() throws SQLException {
        return eventRepository.findAll();
    }

    public List<Event> getEventsByType(String type)
            throws SQLException {

        return eventRepository.findByType(type);
    }

    public Event updateEvent(Event event)
            throws SQLException {

        return eventRepository.update(event);
    }
}