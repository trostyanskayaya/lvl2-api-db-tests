package utils;

import org.testng.ITestResult;

public enum Statuses {
    PASSED(ITestResult.SUCCESS),
    FAILED(ITestResult.FAILURE),
    SKIPPED(ITestResult.SKIP);

    Statuses(int code) {
    }
}
