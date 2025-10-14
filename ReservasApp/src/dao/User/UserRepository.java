package dao.User;

import dao.DAO;
import error.DataAccessException;
import model.User;

public interface UserRepository extends DAO<User> {
    User findByDni(String dni) throws DataAccessException;
    User findByEmail(String email) throws DataAccessException;
}
