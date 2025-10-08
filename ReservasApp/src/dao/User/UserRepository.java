package dao.User;

import model.User;

import java.util.List;

public interface UserRepository {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(int id);
}
