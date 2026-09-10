package db.repositories;

import db.HibernateUtil;
import db.entities.AuthorEntity;
import org.hibernate.Session;

public class AuthorRep extends AbstractRep<AuthorEntity> {
    public AuthorRep() {
        super(AuthorEntity.class);
    }

    public AuthorEntity findByLogin(String login) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from AuthorEntity where login = :login", AuthorEntity.class)
                    .setParameter("login", login).uniqueResult();
        }
    }
}
