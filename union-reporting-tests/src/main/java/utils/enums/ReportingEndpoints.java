package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReportingEndpoints {
    GET_TOKEN("/token/get"),
    GET_TESTS_JSON("/test/get/json"),
    GET_TESTS_XML("/test/get/xml");

    private final String path;
}
