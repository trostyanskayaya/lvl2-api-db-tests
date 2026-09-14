package db.repositories;

import java.util.List;

public interface CrudRepository<T> {
    T save(T entity);
    T update(T entity);
    void delete(T entity);
    List<T> findAll();
}
