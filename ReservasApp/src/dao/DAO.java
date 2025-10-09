package dao;

import java.util.List;

public interface DAO<T> {
    T insert(T obj);
    T update(T obj);
    boolean delete(int id);
    T findById(int id);
    List<T> findAll();
}

