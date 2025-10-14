package service;

import dao.User.UserRepository;
import error.DataAccessException;
import error.ServiceException;
import model.User;
import java.util.List;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        try {
            return userRepository.insert(user);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to create user: " + e.getMessage(), e);
        }
    }

    public User updateUser(User user) {
        try {
            return userRepository.update(user);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to update user: " + e.getMessage(), e);
        }
    }

    public boolean deleteUser(int id) {
        try {
            return userRepository.delete(id);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to delete user: " + e.getMessage(), e);
        }
    }

    public User getUserById(int id) {
        try {
            return userRepository.findById(id);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get user by id: " + e.getMessage(), e);
        }
    }

    public List<User> getAllUsers() {
        try {
            return userRepository.findAll();
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get all users: " + e.getMessage(), e);
        }
    }

    public User getUserByDni(String dni){
        try {
            return userRepository.findByDni(dni);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get user by DNI: " + e.getMessage(), e);
        }
    }

    public User getUserByEmail(String email){
        try {
            return userRepository.findByEmail(email);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get user by email: " + e.getMessage(), e);
        }
    }
}
