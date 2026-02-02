package handler;

import model.User;
import service.UserService;
import server.Request;
import server.Response;

import java.util.Map;

public class UserHandler {

    private static final UserService userService =
            new UserService();

    public static void getAll(Request req, Response res)
            throws Exception {

        res.sendSuccess(
                userService.getAllUsers()
        );
    }

    public static void getById(Request req, Response res)
            throws Exception {

        String id = req.getPathParam("id");

        User user =
                userService.getUserById(id);

        if (user == null) {
            res.sendError(404, "User tidak ditemukan");
            return;
        }

        res.sendSuccess(user);
    }

    public static void create(Request req, Response res)
            throws Exception {

        Map<String, Object> body =
                req.getJSON();

        User user = new User(
                (String) body.get("id"),
                (String) body.get("name"),
                (String) body.get("email"),
                (String) body.get("phone"),
                (String) body.get("role")
        );

        res.sendCreated(
                userService.createUser(user)
        );
    }
}