package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReportingApiParams {
    VARIANT("variant");

    private final String value;
}
