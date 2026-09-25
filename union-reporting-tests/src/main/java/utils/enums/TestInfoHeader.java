package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TestInfoHeader {
    PROJECT_NAME("Project name"),
    TEST_NAME("Test name"),
    TEST_METHOD_NAME("Test method name"),
    STATUS("Status"),
    START_TIME("Start time"),
    END_TIME("End time"),
    DURATION("Duration (H:m:s.S)"),
    ENVIRONMENT("Environment"),
    ATTACHMENT("Attachment");

    private final String value;
}
