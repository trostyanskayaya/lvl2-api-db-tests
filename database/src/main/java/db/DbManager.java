package db;

import aquality.selenium.browser.AqualityServices;
import db.entities.*;
import db.repositories.*;
import dto.TestData;
import lombok.Getter;
import utils.TestEntityUtil;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DbManager {
    private final StatusRep statusRep = new StatusRep();
    private final AuthorRep authorRep = new AuthorRep();
    private final ProjectRep projectRep = new ProjectRep();
    private final SessionRep sessionRep = new SessionRep();
    private final TestRep testRep = new TestRep();

    @Getter
    private AuthorEntity author;
    @Getter
    private ProjectEntity project;
    private SessionEntity session;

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
        TestEntity saved = testRep.save(test);
        AqualityServices.getLogger().info(String.format("Saving test: %s", TestEntityUtil.toString(saved)));
    }

    public List<TestEntity> getCopyTests(List<TestEntity> tests) {
         List<TestEntity> copiesTests = new ArrayList<>();
         for (TestEntity test : tests) {
             TestEntity copy = test.toBuilder()
                     .id(null)
                     .author(author)
                     .project(project)
                     .session(session)
                     .build();
             copiesTests.add(testRep.save(copy));
         }
         return copiesTests;
    }

    public void deleteTests(List<TestEntity> tests) {
        for (TestEntity test : tests) {
            testRep.delete(test);
        }
    }

    public List<TestEntity> updateTests(List<TestEntity> newTests) {
        List<TestEntity> updated = new ArrayList<>();
        for (TestEntity test : newTests) {
            updated.add(testRep.update(test));
        }
        return updated;
    }

    public List<TestEntity> findTestsWithIdenticalDigitsTogetherInId() {
        return testRep.findWithIdenticalDigitsTogetherInId();
    }
}
