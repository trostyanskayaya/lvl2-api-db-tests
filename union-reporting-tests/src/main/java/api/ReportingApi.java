package api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import utils.ApiResponse;
import utils.ApiUtil;
import utils.DateTimeFormats;
import utils.enums.ReportingApiParams;
import utils.enums.ReportingEndpoints;
import utils.readers.ConfigReader;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ReportingApi {
    private ReportingApi() {}

    public static ApiResponse<String> getToken(int variant) {
        Map<String, Object> params = new HashMap<>();
        params.put(ReportingApiParams.VARIANT.getValue(), variant);
        return new ApiResponse<>(ApiUtil.post(ReportingEndpoints.GET_TOKEN.getPath(), params), String.class);
    }

    public static ApiResponse<String> getTestsJson(int projectId){
        Map<String, Object> params = new HashMap<>();
        params.put(ReportingApiParams.PROJECT_ID.getValue(), projectId);
        return new ApiResponse<>(ApiUtil.post(ReportingEndpoints.GET_TESTS_JSON.getPath(), params), String.class);
    }

    public static ApiResponse<String> getTestsXml(int projectId){
        Map<String, Object> params = new HashMap<>();
        params.put(ReportingApiParams.PROJECT_ID.getValue(), projectId);
        return new ApiResponse<>(ApiUtil.post(ReportingEndpoints.GET_TESTS_XML.getPath(), params), String.class);
    }

    public static ApiResponse<String> putTest(String sid, String projectName, String testName, String methodName, String env, LocalDateTime startTime) {
        Map<String, Object> params = new HashMap<>();
        params.put(ReportingApiParams.SID.getValue(), sid);
        params.put(ReportingApiParams.PROJECT_NAME.getValue(), projectName);
        params.put(ReportingApiParams.TEST_NAME.getValue(), testName);
        params.put(ReportingApiParams.METHOD_NAME.getValue(), methodName);
        params.put(ReportingApiParams.ENV.getValue(), env);
        params.put(ReportingApiParams.START_TIME.getValue(),
                startTime.format(DateTimeFormats.SERVER_INPUT));
        return new ApiResponse<>(ApiUtil.post(ReportingEndpoints.PUT_TEST.getPath(), params), String.class);
    }

    public static ApiResponse<String> putLog(String testId, String content, boolean isException) {
        Map<String, Object> params = new HashMap<>();
        params.put(ReportingApiParams.TEST_ID.getValue(), testId);
        params.put(ReportingApiParams.CONTENT.getValue(), content);
        params.put(ReportingApiParams.IS_EXCEPTION.getValue(), isException);
        return new ApiResponse<>(ApiUtil.post(ReportingEndpoints.PUT_LOG.getPath(), params), String.class);
    }

    public static ApiResponse<String> putAttachment(String testId, String content, String contentType) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put(ReportingApiParams.TEST_ID.getValue(), testId);

        Map<String, Object> body = new HashMap<>();
        body.put(ReportingApiParams.CONTENT.getValue(), content);
        body.put(ReportingApiParams.CONTENT_TYPE.getValue(), contentType);
        return new ApiResponse<>(ApiUtil.postBodyWithParams(
                ReportingEndpoints.PUT_ATTACHMENT.getPath(), queryParams, body), String.class);
    }

    public static void init() {
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getApiBaseUrl())
                .build();
    }

}
