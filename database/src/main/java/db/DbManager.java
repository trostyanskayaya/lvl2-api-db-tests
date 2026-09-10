package db;

import db.entities.AuthorEntity;
import db.entities.ProjectEntity;
import db.entities.SessionEntity;
import db.repositories.*;
import dto.TestData;

import java.time.LocalDateTime;

public class DbManager {
    private final StatusRep statusRep = new StatusRep();
    private final AuthorRep authorRep = new AuthorRep();
    private final ProjectRep projectRep = new ProjectRep();
    private final SessionRep sessionRep = new SessionRep();
    private final TestRep testRep = new TestRep();

    private AuthorEntity author;
    private ProjectEntity project;
    private SessionEntity session;

    public void setUp(TestData testData) {
        author = authorRep.findByLogin(testData.getAuthorLogin());
        if (author == null) {
            author = new AuthorEntity();
            author.setLogin(testData.getAuthorLogin());
            author.setEmail(testData.getAuthorEmail());
            author.setName(testData.getAuthorName());
            authorRep.save(author);
        }

        project = projectRep.findByName(testData.getProjectName());
        if (project == null) {
            project = new ProjectEntity();
            project.setName(testData.getAuthorName());
            projectRep.save(project);
        }

        session = new SessionEntity();
        session.setSessionKey(String.valueOf(System.currentTimeMillis()));
        session.setCreatedTime(LocalDateTime.now());
        session.setBuildNumber(sessionRep.findAll().size() + 1L);
        sessionRep.save(session);

    }
}
