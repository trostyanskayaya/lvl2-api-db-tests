package utils;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Objects;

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

    public static Response post(String endpoint, Object body) {
        AqualityServices.getLogger().info(String.format("POST %s, body: %s", endpoint, body));
        Response response = RestAssured.given()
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
}
