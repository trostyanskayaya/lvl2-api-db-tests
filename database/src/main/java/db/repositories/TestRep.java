package db.repositories;

import db.HibernateUtil;
import db.entities.TestEntity;
import org.hibernate.Session;

import java.util.List;

public class TestRep extends AbstractRep<TestEntity> {
    private final String FIND_WITH_IDENTICAL_DIGITS = "select * from test where cast(id as char) regexp '(.)\\\\1' limit 10";

    public TestRep() {
        super(TestEntity.class);
    }

    public List<TestEntity> findWithIdenticalDigitsTogetherInId() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNativeQuery(FIND_WITH_IDENTICAL_DIGITS, TestEntity.class).getResultList();
        }
    }
}
