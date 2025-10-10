package dao.User;

import dao.DAO;
import model.User;

public interface UserRepository extends DAO<User> {
    User findByDni(String dni);
    User findByEmail(String email);
}
