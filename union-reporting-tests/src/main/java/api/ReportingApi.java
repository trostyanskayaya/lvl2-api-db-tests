package api;

import utils.ApiResponse;
import utils.ApiUtil;
import utils.enums.ReportingApiParams;
import utils.enums.ReportingEndpoints;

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
}
