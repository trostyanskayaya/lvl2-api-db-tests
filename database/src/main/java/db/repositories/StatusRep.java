package db.repositories;

import db.HibernateUtil;
import db.entities.StatusEntity;
import org.hibernate.Session;

public class StatusRep extends AbstractRep<StatusEntity> {
    public StatusRep() {
        super(StatusEntity.class);
    }

    public StatusEntity findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from StatusEntity where name = :name", StatusEntity.class).setParameter("name", name).uniqueResult();
        }
    }
}
