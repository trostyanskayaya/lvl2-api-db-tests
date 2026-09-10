package db.repositories;

import db.entities.SessionEntity;

public class SessionRep extends AbstractRep<SessionEntity> {
    public SessionRep() {
        super(SessionEntity.class);
    }
}
