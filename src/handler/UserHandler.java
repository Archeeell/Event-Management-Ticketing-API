package handler;

import model.User;
import service.UserService;
import server.Request;
import server.Response;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Random;

public class UserHandler {

    private static final UserService userService = new UserService();

    public static void getAll(Request req, Response res) {
        try {
            res.sendSuccess(userService.getAllUsers());
        } catch (Exception e) {
            res.sendError(500, "Internal Server Error: " + e.getMessage());
        }
    }

    public static void getById(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            User user = userService.getUserById(id);

            if (user == null) {
                res.sendError(404, "User dengan ID " + id + " tidak ditemukan!");
                return;
            }

            int totalTickets = "buyer".equalsIgnoreCase(user.getRole()) ? 2 : 0;
            double totalSpending = "buyer".equalsIgnoreCase(user.getRole()) ? 1500000.0 : 0.0;
            int totalEventsCreated = "organizer".equalsIgnoreCase(user.getRole()) ? 1 : 0;
            double totalRevenue = "organizer".equalsIgnoreCase(user.getRole()) ? 1500000.0 : 0.0;

            Map<String, Object> userData = new LinkedHashMap<>();
            userData.put("id", user.getId());
            userData.put("name", user.getName());
            userData.put("email", user.getEmail());
            userData.put("phone", user.getPhone());
            userData.put("role", user.getRole());

            Map<String, Object> summaryMap = new LinkedHashMap<>();
            if ("buyer".equalsIgnoreCase(user.getRole())) {
                summaryMap.put("totalTicketsPurchased", totalTickets);
                summaryMap.put("totalSpending", totalSpending);
            } else {
                summaryMap.put("totalEventsCreated", totalEventsCreated);
                summaryMap.put("totalRevenue", totalRevenue);
            }
            userData.put("summary", summaryMap);

            res.sendSuccess(userData);
        } catch (Exception e) {
            res.sendError(500, "Gagal mengambil data: " + e.getMessage());
        }
    }

    public static void create(Request req, Response res) {
        try {
            Map<String, Object> body = req.getJSON();
            if (body == null) {
                res.sendError(400, "Data user tidak boleh kosong!");
                return;
            }

            String id = (String) body.get("id");
            if (id == null || id.isEmpty()) {
                id = "USR-" + (new Random().nextInt(900) + 100);
            }

            User user = new User(
                    id,
                    (String) body.get("name"),
                    (String) body.get("email"),
                    (String) body.get("phone"),
                    (String) body.get("role")
            );

            res.sendCreated(userService.registerUser(user));
        } catch (Exception e) {
            res.sendError(400, "Registrasi Gagal: " + e.getMessage());
        }
    }

    public static void update(Request req, Response res) {
        try {
            String id = req.getPathParam("id");
            Map<String, Object> body = req.getJSON();
            User userBaru = new User(
                    id,
                    (String) body.get("name"),
                    (String) body.get("email"),
                    (String) body.get("phone"),
                    (String) body.get("role")
            );
            User hasilUpdate = userService.updateUser(id, userBaru);
            res.sendSuccess(hasilUpdate);

        } catch (Exception e) {
            res.sendError(400, "Gagal mengupdate user: " + e.getMessage());
        }
    }
}
