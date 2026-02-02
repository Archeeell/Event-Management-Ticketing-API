package handler;

import model.Venue;
import service.VenueService;
import server.Request;
import server.Response;

import java.util.Map;

public class VenueHandler {

    private static final VenueService venueService =
            new VenueService();

    public static void getAll(Request req, Response res)
            throws Exception {

        res.sendSuccess(
                venueService.getAllVenues()
        );
    }

    public static void getById(Request req, Response res)
            throws Exception {

        String id = req.getPathParam("id");

        Venue venue =
                venueService.getVenueById(id);

        if (venue == null) {
            res.sendError(404, "Venue tidak ditemukan");
            return;
        }

        res.sendSuccess(venue);
    }

    public static void create(Request req, Response res)
            throws Exception {

        Map<String, Object> body =
                req.getJSON();

        Venue venue = new Venue(
                (String) body.get("id"),
                (String) body.get("name"),
                (String) body.get("address"),
                ((Number) body.get("maxCapacity")).intValue()
        );

        res.sendCreated(
                venueService.createVenue(venue)
        );
    }
}