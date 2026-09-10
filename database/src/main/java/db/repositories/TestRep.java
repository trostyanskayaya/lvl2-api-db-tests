package db.repositories;

import db.entities.TestEntity;

public class TestRep extends AbstractRep<TestEntity> {
    public TestRep() {
        super(TestEntity.class);
    }
}
