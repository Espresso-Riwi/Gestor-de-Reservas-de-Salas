package dao.User;

import dao.DAO;
import model.User;

import java.util.List;

public interface UserRepository extends DAO<User> {
    User findByDni(String dni);
    User findByEmail(String email);
}
