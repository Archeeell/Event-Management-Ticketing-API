package service;

import model.User;
import repository.UserRepository;

import java.sql.SQLException;
import java.util.List;

public class UserService {

    private final UserRepository userRepository = new UserRepository();

    public User createUser(User user) throws SQLException {
        return userRepository.create(user);
    }

    public User getUserById(String id) throws SQLException {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }

    public List<User> getUsersByRole(String role) throws SQLException {
        return userRepository.findByRole(role);
    }

    public User updateUser(User user) throws SQLException {
        return userRepository.update(user);
    }
}