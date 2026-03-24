import server.Server;
import database.DatabaseManager;
import handler.*;

public class App {

    public static void main(String[] args) throws Exception {
        DatabaseManager.initialize();

        int port = 8080;
        if (args.length == 1) {
            port = Integer.parseInt(args[0]);
        }

        Server server = new Server(port);

        UserHandler userHandler = new UserHandler();
        VenueHandler venueHandler = new VenueHandler();
        EventHandler eventHandler = new EventHandler();
        TicketHandler ticketHandler = new TicketHandler();

        server.get("/api/users", UserHandler::getAll);
        server.get("/api/users/{id}", UserHandler::getById);
        server.post("/api/users", UserHandler::create);
        server.put("/api/users/{id}", UserHandler::update);

        server.get("/api/venues", VenueHandler::getAll);
        server.get("/api/venues/{id}", VenueHandler::getById);
        server.post("/api/venues", VenueHandler::create);
        server.put("/api/venues/{id}", VenueHandler::update);

        server.get("/api/events/price-summary", EventHandler::getAll);
        server.get("/api/reports/sales", EventHandler::getSalesReport);

        server.get("/api/events", EventHandler::getAll);
        server.get("/api/events/{id}", EventHandler::getById);
        server.post("/api/events", EventHandler::create);
        server.put("/api/events/{id}", EventHandler::update);

        server.get("/api/tickets", TicketHandler::getAll);
        server.get("/api/tickets/{id}", TicketHandler::getById);
        server.post("/api/tickets", TicketHandler::purchase);
        server.put("/api/tickets/{id}/refund", TicketHandler::refund);

        System.out.println("\n==================================================");
        System.out.println("  SERVER BERHASIL DINYALAKAN ");
        System.out.printf("  URL Lokal: http://localhost:%d\n", port);

        System.out.println("  Siap menerima permintaan via Postman...");
        System.out.println("==================================================\n");

        server.start();
    }
}
