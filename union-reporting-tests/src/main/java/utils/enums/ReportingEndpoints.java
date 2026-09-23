package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReportingEndpoints {
    GET_TOKEN("/token/get");

    private final String path;
}
