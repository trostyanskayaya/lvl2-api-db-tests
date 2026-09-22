package base;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.enums.HttpHeader;
import utils.readers.ConfigReader;

import java.lang.reflect.Method;

public abstract class TestBase {
    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        ThreadContext.put("testName", method.getName());
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getApiBaseUrl())
                .addHeader(HttpHeader.AUTHORIZATION.getHeaderName(),
                        HttpHeader.AUTHORIZATION.formatValue(ConfigReader.getOauthToken()))
                .setContentType(ContentType.JSON)
                .build();
        AqualityServices.getBrowser().goTo(ConfigReader.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        AqualityServices.getBrowser().quit();
        ThreadContext.clearAll();
    }
}
