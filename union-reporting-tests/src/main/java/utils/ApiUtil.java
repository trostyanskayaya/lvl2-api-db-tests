package utils;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.enums.ReportingEndpoints;

import java.util.Map;

public class ApiUtil {
    private ApiUtil() {}

    public static Response post(String endpoint, Map<String, Object> params) {
        AqualityServices.getLogger().info(String.format("POST %s", endpoint));
        Response response = RestAssured.given()
                .accept(ContentType.JSON)
                .formParams(params)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        logResponse(endpoint, response);
        return response;
    }

    public static Response postBodyWithParams(String endpoint, Map<String, Object> queryParams, Map<String, Object> body) {
        AqualityServices.getLogger().info(String.format("POST %s", endpoint));
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .queryParams(queryParams)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        logResponse(endpoint, response);
        return response;
    }

    private static void logResponse(String endpoint, Response response) {
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), bodyForLog(endpoint, response)));
    }

    private static String bodyForLog(String endpoint, Response response) {
        return ReportingEndpoints.GET_TOKEN.getPath().equals(endpoint)
                ? "***"
                : response.body().asString();
    }
}