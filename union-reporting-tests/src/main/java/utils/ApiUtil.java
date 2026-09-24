package utils;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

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
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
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
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }
}