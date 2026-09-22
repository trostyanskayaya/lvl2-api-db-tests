package api;

import dto.ResourceResponse;
import dto.UploadLinkResponse;
import utils.ApiResponse;
import utils.ApiUtil;
import utils.enums.DiskApiParams;
import utils.enums.DiskEndpoints;

import java.util.HashMap;
import java.util.Map;

public class DiskApi {
    private DiskApi() {}

    public static ApiResponse<String> uploadFile(String uploadUrl, byte[] content, String contentType) {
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

    public static ApiResponse<ResourceResponse> getTrashResources() {
        return new ApiResponse<>(ApiUtil.get(DiskEndpoints.TRASH_RESOURCES.getPath()), ResourceResponse.class);
    }

    public static ApiResponse<String> restoreFromTrash(String trashPath) {
        Map<String, Object> params = new HashMap<>();
        params.put(DiskApiParams.PATH.getValue(), trashPath);
        return new ApiResponse<>(ApiUtil.put(DiskEndpoints.TRASH_RESTORE.getPath(), params), String.class);
    }

    public static ApiResponse<String> deletePermanently(String fileName) {
        Map<String, Object> params = new HashMap<>();
        params.put(DiskApiParams.PATH.getValue(), String.format("/%s", fileName));
        params.put("permanently", true);
        return new ApiResponse<>(ApiUtil.delete(DiskEndpoints.RESOURCES.getPath(), params), String.class);
    }
}
