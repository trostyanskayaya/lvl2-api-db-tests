package api;

import dto.UploadLinkResponse;
import io.restassured.http.ContentType;
import utils.ApiResponse;
import utils.ApiUtil;
import utils.DiskApiParams;
import utils.DiskEndpoints;

import java.util.HashMap;
import java.util.Map;

public class DiskApi {
    private DiskApi() {}

    public static ApiResponse<String> uploadFile(String uploadUrl, byte[] content, ContentType contentType) {
        return new ApiResponse<>(ApiUtil.put(uploadUrl, content, contentType), String.class);
    }

    public static ApiResponse<UploadLinkResponse> getUploadLink(String path, boolean overwrite) {
        Map<String, Object> params = new HashMap<>();
        params.put(DiskApiParams.PATH.getValue(), path);
        params.put(DiskApiParams.OVERWRITE.getValue(), overwrite);
        return new ApiResponse<>(ApiUtil.get(DiskEndpoints.UPLOAD.getPath(), params), UploadLinkResponse.class);
    }

    public static ApiResponse<String> moveResponse(String from, String path) {
        Map<String, Object> params = new HashMap<>();
        params.put(DiskApiParams.FROM.getValue(), from);
        params.put(DiskApiParams.PATH.getValue(), path);
        return new ApiResponse<>(ApiUtil.post(DiskEndpoints.MOVE.getPath(), params), String.class);
    }
}
