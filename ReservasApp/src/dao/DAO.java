package dao;

import error.DataAccessException;
import java.util.List;

public interface DAO<T> {
    T insert(T obj) throws DataAccessException;
    T update(T obj) throws DataAccessException;
    boolean delete(int id) throws DataAccessException;
    T findById(int id) throws DataAccessException;
    List<T> findAll() throws DataAccessException;
}
