package utils;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.response.Response;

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
}
