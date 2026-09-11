package db.repositories;

import db.HibernateUtil;
import db.entities.StatusEntity;
import org.hibernate.Session;

public class StatusRep extends AbstractRep<StatusEntity> {
    private final String FIND_BY_NAME = "from StatusEntity where name = :name";

    public StatusRep() {
        super(StatusEntity.class);
    }

    public StatusEntity findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(FIND_BY_NAME, StatusEntity.class).setParameter("name", name).uniqueResult();
        }
    }
}
