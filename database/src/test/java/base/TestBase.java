package base;

import db.repositories.*;
import io.restassured.RestAssured;
import org.apache.logging.log4j.ThreadContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.Specifications;
import utils.readers.ConfigReader;

import java.lang.reflect.Method;

public abstract class TestBase {

    @BeforeClass
    public void setUpClass() {
        RestAssured.requestSpecification = Specifications.requestSpec(ConfigReader.getBaseUrl());
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        ThreadContext.put("testName", method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        ThreadContext.clearAll();
    }
}