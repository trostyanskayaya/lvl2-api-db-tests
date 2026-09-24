package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReportingApiParams {
    VARIANT("variant"),
    PROJECT_ID("projectId");

    private final String value;
}
