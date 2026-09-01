package base;

import aquality.selenium.browser.AqualityServices;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.readers.ConfigReader;

import java.lang.reflect.Method;


public abstract class TestBase {
    @BeforeMethod (alwaysRun = true)
    public void setUp(Method method) {
        ThreadContext.put("testName", method.getName());
        AqualityServices.getBrowser().goTo(ConfigReader.getBaseUrl());
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        AqualityServices.getBrowser().quit();
        ThreadContext.clearAll();
    }
}
