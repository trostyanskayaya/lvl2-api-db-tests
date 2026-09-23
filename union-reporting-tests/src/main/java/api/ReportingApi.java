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
}
