package db.repositories;

import db.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public abstract class AbstractRep<T> implements CrudRepository<T> {
    private final String FIND_ALL = "from %s";
    private final Class<T> clazz;

    protected AbstractRep(Class<T> clazz) {
        this.clazz = clazz;
    }

    protected T findByField(String name, String value) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(String.format("from %s where %s = :value", clazz.getSimpleName(), name), clazz)
                    .setParameter("value", value).uniqueResult();
        }
    }

    @Override
    public T save(T entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            T merged = session.merge(entity);
            transaction.commit();
            return merged;
        } catch (HibernateException hibernateException) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw hibernateException;
        }
    }

    @Override
    public T update(T entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            T merged = session.merge(entity);
            transaction.commit();
            return merged;
        } catch (HibernateException hibernateException) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw hibernateException;
        }
    }

    @Override
    public void delete(T entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(entity);
            transaction.commit();
        } catch (HibernateException hibernateException) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw hibernateException;
        }
    }

    @Override
    public List<T> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(String.format(FIND_ALL, clazz.getSimpleName()), clazz).getResultList();
        }
    }
}
