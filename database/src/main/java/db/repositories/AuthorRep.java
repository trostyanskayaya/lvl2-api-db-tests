package db.repositories;

import db.HibernateUtil;
import db.entities.AuthorEntity;
import org.hibernate.Session;

public class AuthorRep extends AbstractRep<AuthorEntity> {
    private final String FIND_BY_LOGIN = "from AuthorEntity where login = :login";
    private static final String LOGIN_PARAM = "login";

    public AuthorRep() {
        super(AuthorEntity.class);
    }

    public AuthorEntity findByLogin(String login) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(FIND_BY_LOGIN, AuthorEntity.class)
                    .setParameter(LOGIN_PARAM, login).uniqueResult();
        }
    }
}
