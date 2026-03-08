package handler;

import model.*;
import service.EventService;
import service.UserService;
import server.Request;
import server.Response;
import java.util.Map;

public class EventHandler {

    private static final EventService eventService = new EventService();
    private static final UserService userService = new UserService();

    public static void getAll(Request req, Response res) throws Exception {
        res.sendSuccess(eventService.getAllEvents());
    }

    public static void getById(Request req, Response res) throws Exception {
        String id = req.getPathParam("id");
        Event event = eventService.getEventById(id);

        if (event == null) {
            res.sendError(404, "Event tidak ditemukan");
            return;
        }

        java.util.Map<String, Object> jsonResponse = new java.util.LinkedHashMap<>();
        jsonResponse.put("id", event.getId());
        jsonResponse.put("type", event.getType());
        jsonResponse.put("name", event.getName());

        Venue venue = eventService.getVenueById(event.getVenueId());
        java.util.Map<String, Object> venueMap = new java.util.LinkedHashMap<>();
        venueMap.put("id", event.getVenueId());
        venueMap.put("name", venue != null ? venue.getName() : "Unknown Venue");
        jsonResponse.put("venue", venueMap);


        User organizer = userService.getUserById(event.getOrganizerId());
        java.util.Map<String, Object> orgMap = new java.util.LinkedHashMap<>();
        orgMap.put("id", event.getOrganizerId());
        orgMap.put("name", organizer != null ? organizer.getName() : "Unknown Organizer");
        jsonResponse.put("organizer", orgMap);

        jsonResponse.put("date", event.getDate());
        jsonResponse.put("basePrice", event.getBasePrice());

        java.util.Map<String, Object> priceList = new java.util.LinkedHashMap<>();
        double base = event.getBasePrice();
        if ("concert".equalsIgnoreCase(event.getType())) {
            priceList.put("vip", base * 3.0);
            priceList.put("regular", base * 1.0);
            priceList.put("festival", base * 0.7);
        } else if ("sport_match".equalsIgnoreCase(event.getType())) {
            priceList.put("tribune", base * 1.0);
            priceList.put("vip", base * 2.5);
            priceList.put("vvip", base * 5.0);
        } else {
            priceList.put("general", base);
        }
        jsonResponse.put("priceList", priceList);

        java.util.Map<String, Object> remainingCapacity = new java.util.LinkedHashMap<>();
        if ("concert".equalsIgnoreCase(event.getType())) {
            remainingCapacity.put("vip", 100);
            remainingCapacity.put("regular", 500);
            remainingCapacity.put("festival", 1000);
        } else if ("sport_match".equalsIgnoreCase(event.getType())) {
            remainingCapacity.put("tribune", 1000);
            remainingCapacity.put("vip", 100);
            remainingCapacity.put("vvip", 50);
        } else {
            remainingCapacity.put("general", 200);
        }
        jsonResponse.put("remainingCapacity", remainingCapacity);

        boolean isRefundable = event instanceof Refundable;
        jsonResponse.put("refundable", isRefundable);
        if (isRefundable) {
            if ("concert".equalsIgnoreCase(event.getType())) {
                jsonResponse.put("refundPolicy", "100% if >14 days, 50% if 7-14 days, 0% if <7 days");
            } else {
                jsonResponse.put("refundPolicy", "100% if >1 day, 0% if <=1 day");
            }
        }

        res.sendSuccess(jsonResponse);
    }

    public static void create(Request req, Response res) throws Exception {
        Map<String, Object> body = req.getJSON();
        String type = (String) body.get("type");

        String id = (String) body.get("id");
        if (id == null || id.isEmpty()) {
            id = "EVT-" + (int)(Math.random() * 900 + 100);
        }

        Event event;
        switch (type != null ? type.toLowerCase() : "") {
            case "concert":
                event = new Concert(id, (String) body.get("name"), (String) body.get("venueId"), (String) body.get("organizerId"), (String) body.get("date"), ((Number) body.get("basePrice")).doubleValue());
                break;
            case "seminar":
                event = new Seminar(id, (String) body.get("name"), (String) body.get("venueId"), (String) body.get("organizerId"), (String) body.get("date"), ((Number) body.get("basePrice")).doubleValue());
                break;
            default:
                event = new SportMatch(id, (String) body.get("name"), (String) body.get("venueId"), (String) body.get("organizerId"), (String) body.get("date"), ((Number) body.get("basePrice")).doubleValue());
        }

        res.sendCreated(eventService.createEvent(event));
    }

    public static void update(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            Map<String, Object> body = req.getJSON();
            if (body == null) {
                res.sendError(400, "Body tidak boleh kosong");
                return;
            }

            String type = (String) body.get("type");
            String name = (String) body.get("name");
            String venueId = (String) body.get("venueId");
            String organizerId = (String) body.get("organizerId");
            String date = (String) body.get("date");
            double basePrice = body.get("basePrice") != null ? ((Number) body.get("basePrice")).doubleValue() : 0.0;

            Event eventBaru;
            switch (type != null ? type.toLowerCase() : "") {
                case "concert":
                    eventBaru = new Concert(id, name, venueId, organizerId, date, basePrice);
                    break;
                case "seminar":
                    eventBaru = new Seminar(id, name, venueId, organizerId, date, basePrice);
                    break;
                default:
                    eventBaru = new SportMatch(id, name, venueId, organizerId, date, basePrice);
            }

            Event hasilUpdate = eventService.updateEvent(id, eventBaru);
            res.sendSuccess(hasilUpdate);

        } catch (Exception e) {
            res.sendError(400, "Gagal mengupdate event: " + e.getMessage());
        }
    }

    public static void getSalesReport(Request req, Response res) {
        try {
            String eventId = req.getQueryParam("eventId");
            if (eventId == null || eventId.isEmpty()) {
                res.sendError(400, "Query parameter 'eventId' wajib diisi!");
                return;
            }
            java.util.Map<String, Object> reportData = eventService.getSalesReport(eventId);
            if (reportData == null) {
                res.sendError(404, "Laporan tidak ditemukan karena Event ID tidak valid.");
                return;
            }
            res.sendSuccess(reportData);
        } catch (Exception e) {
            res.sendError(500, "Gagal memuat laporan penjualan: " + e.getMessage());
        }
    }
}
