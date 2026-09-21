package utils;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class ApiUtil {
    private ApiUtil() {}

    public static Response get(String endpoint) {
        AqualityServices.getLogger().info(String.format("GET %s", endpoint));
        Response response = RestAssured.given()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response get(String endpoint, Map<String, Object> params) {
        AqualityServices.getLogger().info(String.format("GET %s", endpoint));
        Response response = RestAssured.given()
                .queryParams(params)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response post(String endpoint) {
        AqualityServices.getLogger().info(String.format("POST %s", endpoint));
        Response response = RestAssured.given()
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response post(String endpoint, Map<String, Object> params) {
        AqualityServices.getLogger().info(String.format("POST %s", endpoint));
        Response response = RestAssured.given()
                .queryParams(params)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response delete(String endpoint) {
        AqualityServices.getLogger().info(String.format("DELETE %s", endpoint));
        Response response = RestAssured.given()
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response delete(String endpoint, Map<String, Object> params) {
        AqualityServices.getLogger().info(String.format("DELETE %s", endpoint));
        Response response = RestAssured.given()
                .queryParams(params)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response put(String endpoint, byte[] body, String contentType) {
        AqualityServices.getLogger().info(String.format("PUT %s", endpoint));
        Response response = RestAssured.given()
                .contentType(contentType)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }

    public static Response put(String endpoint, Map<String, Object> params) {
        AqualityServices.getLogger().info(String.format("PUT %s", endpoint));
        Response response = RestAssured.given()
                .queryParams(params)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, content-type: %s, body: %s",
                response.statusCode(), response.contentType(), response.body().asString()));
        return response;
    }
}
