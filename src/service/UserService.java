package service;

import model.User;
import repository.UserRepository;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

public class UserService {
    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public User registerUser(User user) throws SQLException {
        if (user.getId() == null || user.getId().isEmpty()) {
            int randomNum = new Random().nextInt(900) + 100;
            user.setId("USR-" + randomNum);
        }

        if (user.getName() == null || user.getEmail() == null) {
            throw new IllegalArgumentException("Nama dan Email tidak boleh kosong!");
        }
        return userRepository.create(user);
    }

    public User getUserById(String id) throws SQLException {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }

    public User updateUser(String id, User updatedUser) {
        try {
            return userRepository.update(updatedUser);

        } catch (Exception e) {
            throw new RuntimeException("Gagal mengupdate user di database: " + e.getMessage());
        }
    }
}

