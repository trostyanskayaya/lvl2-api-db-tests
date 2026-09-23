package utils;

import io.restassured.response.Response;
import lombok.Getter;

@Getter
public class ApiResponse<T> {
    private final int statusCode;
    private final String contentType;
    private final T body;
    private final Response emptyResponse;

    public ApiResponse(Response response, Class<T> clazz) {
        this.statusCode = response.getStatusCode();
        this.contentType = response.getContentType();
        this.body = clazz == String.class ? clazz.cast(response.body().asString()) : response.as(clazz);
        this.emptyResponse = response;
    }
}