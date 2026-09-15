package db.repositories;

import db.entities.AuthorEntity;

public class AuthorRep extends AbstractRep<AuthorEntity> {
    private static final String LOGIN_PARAM = "login";

    public AuthorRep() {
        super(AuthorEntity.class);
    }

    public AuthorEntity findByLogin(String login) {
        return findByField(LOGIN_PARAM, login);
    }

    public AuthorEntity getOrCreate(AuthorEntity author) {
        author = findByLogin(author.getLogin());
        return author != null ? author : save(author);
    }
}
