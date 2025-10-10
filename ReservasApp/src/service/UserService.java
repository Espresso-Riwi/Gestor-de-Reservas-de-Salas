package service;

import dao.User.UserRepository;
import model.User;
import java.util.List;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.insert(user);
    }

    public User updateUser(User user) {
        return userRepository.update(user);
    }

    public boolean deleteUser(int id) {
        return userRepository.delete(id);
    }

    public User getUserById(int id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByDni(String dni){
        return userRepository.findByDni(dni);
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

}
