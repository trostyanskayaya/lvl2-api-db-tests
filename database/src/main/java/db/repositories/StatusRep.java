package db.repositories;

import db.entities.StatusEntity;

public class StatusRep extends AbstractRep<StatusEntity> {
    private static final String NAME_PARAM = "name";

    public StatusRep() {
        super(StatusEntity.class);
    }

    public StatusEntity findByName(String name) {
        return findByField(NAME_PARAM, name);
    }
}
