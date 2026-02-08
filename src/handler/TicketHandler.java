package handler;

import model.*;
import service.TicketService;
import service.EventService;
import service.UserService;
import server.Request;
import server.Response;
import java.util.Map;

public class TicketHandler {

    private static final TicketService ticketService = new TicketService();
    private static final EventService eventService = new EventService();
    private static final UserService userService = new UserService();

    public static void getAll(Request req, Response res) throws Exception {
        res.sendSuccess(ticketService.getAllTickets());
    }

    public static void getById(Request req, Response res) throws Exception {
        String id = req.getPathParam("id");
        Ticket ticket = ticketService.getTicketById(id);

        if (ticket == null) {
            res.sendError(404, "Tiket tidak ditemukan");
            return;
        }

        java.util.Map<String, Object> jsonResponse = new java.util.LinkedHashMap<>();
        jsonResponse.put("id", ticket.getId());

        Event event = eventService.getEventById(ticket.getEventId());
        jsonResponse.put("event", event != null ? event.getName() : "Unknown Event");
        jsonResponse.put("eventType", event != null ? event.getType() : "unknown");

        User buyer = userService.getUserById(ticket.getUserId());
        java.util.Map<String, Object> buyerMap = new java.util.LinkedHashMap<>();
        buyerMap.put("id", ticket.getUserId());
        buyerMap.put("name", buyer != null ? buyer.getName() : "Unknown Buyer");
        jsonResponse.put("buyer", buyerMap);

        jsonResponse.put("category", ticket.getCategory());
        jsonResponse.put("quantity", ticket.getQuantity());
        jsonResponse.put("unitPrice", ticket.getUnitPrice());
        jsonResponse.put("totalPrice", ticket.getTotalPrice());
        jsonResponse.put("purchaseDate", ticket.getPurchaseDate());
        jsonResponse.put("status", ticket.getStatus() != null ? ticket.getStatus().toLowerCase() : "active");

        res.sendSuccess(jsonResponse);
    }

    public static void purchase(Request req, Response res) throws Exception {
        Map<String, Object> body = req.getJSON();

        String id = (String) body.get("id");
        if (id == null || id.isEmpty()) {
            id = "TKT-" + (int)(Math.random() * 900 + 100);
        }

        String eventId = (String) body.get("eventId");
        String category = (String) body.get("category");
        int quantity = ((Number) body.get("quantity")).intValue();

        Event event = eventService.getEventById(eventId);
        double unitPrice = 0;
        if (event != null) {
            if ("concert".equalsIgnoreCase(event.getType())) {
                double base = event.getBasePrice();
                unitPrice = "vip".equalsIgnoreCase(category) ? base * 3.0 : "festival".equalsIgnoreCase(category) ? base * 0.7 : base;
            } else if ("sport_match".equalsIgnoreCase(event.getType())) {
                double base = event.getBasePrice();
                unitPrice = "vvip".equalsIgnoreCase(category) ? base * 5.0 : "vip".equalsIgnoreCase(category) ? base * 2.5 : base;
            } else {
                unitPrice = event.getBasePrice();
            }
        }
        double totalPrice = unitPrice * quantity;

        Ticket ticket = new Ticket(
                id,
                eventId,
                (String) body.get("userId"),
                category,
                quantity,
                unitPrice,
                totalPrice,
                (String) body.get("purchaseDate"),
                "ACTIVE",
                0
        );

        res.sendCreated(ticketService.purchaseTicket(ticket));
    }

    public static void refund(Request req, Response res) throws Exception {
        String id = req.getPathParam("id");
        Ticket ticket = ticketService.getTicketById(id);

        if (ticket == null) {
            res.sendError(404, "Tiket tidak ditemukan");
            return;
        }

        Event event = eventService.getEventById(ticket.getEventId());
        if (event != null && !(event instanceof Refundable)) {
            res.sendError(400, event.getType() + " Performance/Match events do not support refunds");
            return;
        }

        ticketService.refundTicket(id);
        Ticket updatedTicket = ticketService.getTicketById(id);

        java.util.Map<String, Object> jsonResponse = new java.util.LinkedHashMap<>();
        jsonResponse.put("id", ticket.getId());
        jsonResponse.put("event", event != null ? event.getName() : "Unknown Event");
        jsonResponse.put("totalPaid", ticket.getTotalPrice());
        jsonResponse.put("refundPercentage", 100);
        jsonResponse.put("refundAmount", ticket.getTotalPrice());
        jsonResponse.put("status", updatedTicket != null ? updatedTicket.getStatus().toLowerCase() : "refunded");

        java.util.Map<String, Object> wrapper = new java.util.LinkedHashMap<>();
        wrapper.put("status", "success");
        wrapper.put("data", jsonResponse);

        res.sendSuccess(wrapper);
    }
}
