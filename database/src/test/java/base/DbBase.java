package base;

import db.DbManager;
import lombok.Getter;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.readers.TestDataReader;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

public class DbBase extends TestBase {
    @Getter
    private final DbManager dbManager = new DbManager();
    private LocalDateTime testStartTime;

    @BeforeClass
    public void setUpDb() {
        dbManager.setUp(TestDataReader.getTestData());
    }

    @BeforeMethod(alwaysRun = true)
    public void setUpTestTime(Method method) {
        testStartTime = LocalDateTime.now();
    }

    @AfterMethod(alwaysRun = true)
    public void saveResult(ITestResult result) {
        String statusResult = switch (result.getStatus()) {
            case ITestResult.SUCCESS -> "PASSED";
            case ITestResult.FAILURE -> "FAILED";
            case ITestResult.SKIP -> "SKIPPED";
            default -> throw new IllegalStateException("Unexpected value: " + result.getStatus());
        };
        dbManager.saveTestData(result.getName(), result.getMethod().getMethodName(), testStartTime, statusResult);
    }
}
