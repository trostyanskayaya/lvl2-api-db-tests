package tests;

import api.ReportingApi;
import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProjectsPage;
import utils.readers.TestDataReader;

public class ReportingTest extends TestBase {
    private static final String TOKEN_COOKIE = "token";

    @Test
    public void getToken() {
        String token = ReportingApi.getToken(
                TestDataReader.getTestData().getVariant()).getBody();
        Assert.assertNotNull(token, "Token should not be null");

        AqualityServices.getBrowser().getDriver().manage().addCookie(
                new org.openqa.selenium.Cookie(TOKEN_COOKIE, token));
        AqualityServices.getBrowser().refresh();

        ProjectsPage projectsPage = new ProjectsPage();
        Assert.assertEquals(projectsPage.getFooterVersion(),
                TestDataReader.getTestData().getVariant(),
                "Footer version should match variant");

    }
}
