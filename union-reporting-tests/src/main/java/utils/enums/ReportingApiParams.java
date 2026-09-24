package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReportingApiParams {
    VARIANT("variant"),
    PROJECT_ID("projectId"),
    SID("SID"),
    PROJECT_NAME("projectName"),
    TEST_NAME("testName"),
    METHOD_NAME("methodName"),
    ENV("env"),
    TEST_ID("testId"),
    CONTENT("content"),
    CONTENT_TYPE("contentType"),
    IS_EXCEPTION("isException"),
    START_TIME("startTime");

    private final String value;
}
