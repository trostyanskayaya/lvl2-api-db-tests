package db;

import aquality.selenium.browser.AqualityServices;
import db.entities.*;
import db.repositories.*;
import dto.TestData;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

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
    private StatusEntity status;

    public void setUp(TestData testData) {
        AqualityServices.getLogger().info(String.format("Looking for author: %s", testData.getAuthorLogin()));
        author = authorRep.findByLogin(testData.getAuthorLogin());
        if (author == null) {
            AqualityServices.getLogger().info("Author not found, creating a new");
            author = new AuthorEntity();
            author.setLogin(testData.getAuthorLogin());
            author.setEmail(testData.getAuthorEmail());
            author.setName(testData.getAuthorName());
            author = authorRep.save(author);
        } else {
            AqualityServices.getLogger().info(String.format("Author found: %s", author.getName()));
        }

        AqualityServices.getLogger().info(String.format("Looking for project: %s", testData.getProjectName()));
        project = projectRep.findByName(testData.getProjectName());
        if (project == null) {
            AqualityServices.getLogger().info("Project not found, creating new");
            project = new ProjectEntity();
            project.setName(testData.getProjectName());
            project = projectRep.save(project);
        } else {
            AqualityServices.getLogger().info(String.format("Project found: %s", project.getName()));
        }

        AqualityServices.getLogger().info("Creating new session");
        session = new SessionEntity();
        session.setSessionKey(String.valueOf(System.currentTimeMillis()));
        session.setCreatedTime(LocalDateTime.now());
        session.setBuildNumber(sessionRep.findAll().size() + 1L);
        session = sessionRep.save(session);
        AqualityServices.getLogger().info(String.format("Session created, key: %s", session.getSessionKey()));
    }

    public void saveTestData(String name, String methodName, LocalDateTime startTime, String statusName) {
        AqualityServices.getLogger().info(String.format("Test result: %s - %s", name, statusName));
        StatusEntity status = statusRep.findByName(statusName);
        TestEntity test = new TestEntity();
        test.setName(name);
        test.setMethodName(methodName);
        test.setStartTime(startTime);
        test.setEndTime(LocalDateTime.now());
        test.setEnv(TestDataReader.getTestData().getEnv());
        test.setBrowser(ConfigReader.getBrowser());
        test.setAuthor(author);
        test.setProject(project);
        test.setSession(session);
        test.setStatus(status);
        testRep.save(test);
    }
}
