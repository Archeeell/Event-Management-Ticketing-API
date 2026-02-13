package handler;

import model.Venue;
import server.Request;
import server.Response;
import service.EventService;
import java.util.Map;
import java.util.Random;

public class VenueHandler {

    private static final EventService eventService = new EventService();

    public static void create(Request req, Response res) {
        try {
            Map<String, Object> body = req.getJSON();
            if (body == null) {
                res.sendError(400, "Body tidak boleh kosong");
                return;
            }

            String id = (String) body.get("id");
            if (id == null || id.isEmpty()) {
                id = "VNU-" + (new Random().nextInt(900) + 100);
            }

            String name = (String) body.get("name");
            String address = (String) body.get("address");
            int maxCapacity = body.get("maxCapacity") != null ? ((Number) body.get("maxCapacity")).intValue() : 0;

            Venue savedVenue = eventService.createVenue(id, name, address, maxCapacity);
            res.sendCreated(savedVenue);
        } catch (Exception e) {
            res.sendError(400, "Gagal membuat venue: " + e.getMessage());
        }
    }

    public static void getAll(Request req, Response res) {
        try {
            java.util.Map<String, String> fallback = new java.util.HashMap<>();
            fallback.put("message", "Fungsi getAll belum diimplementasikan di Service");
            res.sendSuccess(fallback);
        } catch (Exception e) {
            res.sendError(500, "Error: " + e.getMessage());
        }
    }

    public static void getById(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            Venue venue = eventService.getVenueById(id);

            if (venue == null) {
                res.sendError(404, "Venue tidak ditemukan");
                return;
            }

            java.util.Map<String, Object> venueData = new java.util.LinkedHashMap<>();
            venueData.put("id", venue.getId());
            venueData.put("name", venue.getName());
            venueData.put("address", venue.getAddress());
            venueData.put("maxCapacity", venue.getMaxCapacity());

            java.util.List<java.util.Map<String, Object>> eventsList = new java.util.ArrayList<>();
            venueData.put("events", eventsList);

            java.util.Map<String, Object> jsonResponse = new java.util.LinkedHashMap<>();
            jsonResponse.put("status", "success");
            jsonResponse.put("data", venueData);

            res.sendSuccess(jsonResponse);
        } catch (Exception e) {
            res.sendError(500, "Error internal server: " + e.getMessage());
        }
    }
}
