package base;

import db.DbManager;
import db.repositories.*;
import io.restassured.RestAssured;
import org.apache.logging.log4j.ThreadContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.Specifications;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

public abstract class TestBase {
    private final DbManager dbManager = new DbManager();
    private LocalDateTime testStartTime;

    @BeforeClass
    public void setUpClass() {
        RestAssured.requestSpecification = Specifications.requestSpec(ConfigReader.getBaseUrl());
        dbManager.setUp(TestDataReader.getTestData());
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        ThreadContext.put("testName", method.getName());
        testStartTime = LocalDateTime.now();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        String statusResult = switch (result.getStatus()) {
            case ITestResult.SUCCESS -> "PASSED";
            case ITestResult.FAILURE -> "FAILED";
            case ITestResult.SKIP -> "SKIPPED";
            default -> throw new IllegalStateException("Unexpected value: " + result.getStatus());
        };
        dbManager.saveTestData(result.getName(), result.getMethod().getMethodName(), testStartTime, statusResult);
        ThreadContext.clearAll();
    }
}