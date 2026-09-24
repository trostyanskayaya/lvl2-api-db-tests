package base;

import aquality.selenium.browser.AqualityServices;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.readers.ConfigReader;
import utils.readers.CredentialsReader;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public abstract class TestBase {
    protected static final String SID = String.valueOf(System.currentTimeMillis());
    protected static final LocalDateTime START_TIME = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    protected String testName;
    protected String methodName;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method){
        testName = method.getDeclaringClass().getName();
        methodName = method.getName();
        ThreadContext.put("testName", method.getName());
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getApiBaseUrl())
                .build();
        String baseUrl = ConfigReader.getBaseUrl();
        String login = CredentialsReader.getCredentials().getLogin();
        String password = CredentialsReader.getCredentials().getPassword();
        String urlWithAuth = baseUrl.replace("://",
                String.format("://%s:%s@", login, password));
        AqualityServices.getBrowser().goTo(urlWithAuth);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        AqualityServices.getBrowser().quit();
        ThreadContext.clearAll();
    }
}
