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
                .then().log().all()
                .extract()
                .response();
        AqualityServices.getLogger().info(String.format("Response status: %d, body: %s",
                response.statusCode(), response.body().asString()));
        return response;
    }
}
