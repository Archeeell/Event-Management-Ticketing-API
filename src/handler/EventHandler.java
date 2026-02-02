package handler;

import model.*;
import service.EventService;
import server.Request;
import server.Response;

import java.util.Map;

public class EventHandler {

    private static final EventService eventService =
            new EventService();

    public static void getAll(Request req, Response res)
            throws Exception {

        res.sendSuccess(
                eventService.getAllEvents()
        );
    }

    public static void getById(Request req, Response res)
            throws Exception {

        String id = req.getPathParam("id");

        res.sendSuccess(
                eventService.getEventById(id)
        );
    }

    public static void create(Request req, Response res)
            throws Exception {

        Map<String, Object> body =
                req.getJSON();

        String type =
                (String) body.get("type");

        Event event;

        switch (type) {

            case "concert":
                event = new Concert(
                        (String) body.get("id"),
                        (String) body.get("name"),
                        (String) body.get("venueId"),
                        (String) body.get("organizerId"),
                        (String) body.get("date"),
                        ((Number) body.get("basePrice")).doubleValue()
                );
                break;

            case "seminar":
                event = new Seminar(
                        (String) body.get("id"),
                        (String) body.get("name"),
                        (String) body.get("venueId"),
                        (String) body.get("organizerId"),
                        (String) body.get("date"),
                        ((Number) body.get("basePrice")).doubleValue()
                );
                break;

            default:
                event = new SportMatch(
                        (String) body.get("id"),
                        (String) body.get("name"),
                        (String) body.get("venueId"),
                        (String) body.get("organizerId"),
                        (String) body.get("date"),
                        ((Number) body.get("basePrice")).doubleValue()
                );
        }

        res.sendCreated(
                eventService.createEvent(event)
        );
    }
}