package db.repositories;

import java.util.List;

public interface CrudRepository<T> {
    T save(T entity);
    T update(T entity);
    void delete(T entity);
    T findById(long id);
    List<T> findAll();
}
