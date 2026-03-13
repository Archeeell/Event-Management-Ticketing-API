package handler;

import model.Venue;
import server.Request;
import server.Response;
import service.VenueService;
import java.util.Map;
import java.util.Random;

public class VenueHandler {

    private static final VenueService venueService = new VenueService();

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
            Venue venue = new Venue(id, name, address, maxCapacity);
            Venue savedVenue = venueService.createVenue(venue);
            res.sendCreated(savedVenue);
        } catch (Exception e) {
            res.sendError(400, "Gagal membuat venue: " + e.getMessage());
        }
    }

    public static void getAll(Request req, Response res) {
        try {
            res.sendSuccess(venueService.getAllVenues());
        } catch (Exception e) {
            res.sendError(500, "Error: " + e.getMessage());
        }
    }

    public static void getById(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            Venue venue = venueService.getVenueById(id);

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

    public static void update(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            Map<String, Object> body = req.getJSON();
            if (body == null) {
                res.sendError(400, "Body tidak boleh kosong");
                return;
            }
            String name = (String) body.get("name");
            String address = (String) body.get("address");
            int maxCapacity = body.get("maxCapacity") != null ? ((Number) body.get("maxCapacity")).intValue() : 0;

            Venue venueBaru = new Venue(id, name, address, maxCapacity);
            Venue hasilUpdate = venueService.updateVenue(id, venueBaru);

            res.sendSuccess(hasilUpdate);
        } catch (Exception e) {
            res.sendError(400, "Gagal mengupdate venue: " + e.getMessage());
        }
    }
}
