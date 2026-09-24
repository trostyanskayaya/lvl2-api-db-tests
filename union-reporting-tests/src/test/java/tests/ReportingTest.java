package tests;

import api.ReportingApi;
import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import com.fasterxml.jackson.core.type.TypeReference;
import dto.TestInfo;
import dto.TestInfoApi;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AllTestsPage;
import pages.ProjectsPage;
import utils.ApiResponse;
import utils.JsonParser;
import utils.readers.TestDataReader;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class ReportingTest extends TestBase {
    private static final String TOKEN_COOKIE = "token";

    @Test
    public void getToken() {
        AqualityServices.getLogger().info("1. Get a token according to the option number via the API.");
        String token = ReportingApi.getToken(
                TestDataReader.getTestData().getVariant()).getBody();
        Assert.assertNotNull(token, "Token should not be null");

        AqualityServices.getLogger().info("2. Use cookies to transmit the generated token.");
        AqualityServices.getBrowser().getDriver().manage().addCookie(
                new org.openqa.selenium.Cookie(TOKEN_COOKIE, token));
        AqualityServices.getBrowser().refresh();

        ProjectsPage projectsPage = new ProjectsPage();
        Assert.assertEquals(projectsPage.getFooterVersion(),
                TestDataReader.getTestData().getVariant(),
                "Footer version should match variant");

        AqualityServices.getLogger().info("3. Go to the project page. Get the list of tests via API.");
        int projectId = projectsPage.getProjectId(TestDataReader.getTestData().getProjectName());
        projectsPage.clickProject(TestDataReader.getTestData().getProjectName());
        ApiResponse<String> testsResponse = ReportingApi.getTestsJson(projectId);
        Assert.assertEquals(testsResponse.getStatusCode(), HttpStatus.SC_OK,
                String.format("Status code should be %d", HttpStatus.SC_OK));

        List<TestInfoApi> apiTests = JsonParser.parseList(testsResponse.getBody(), new TypeReference<>() {});
        AllTestsPage allTestsPage = new AllTestsPage();
        List<TestInfo> uiTests = allTestsPage.getTests();
        AqualityServices.getLogger().info("UI tests count: " + uiTests.size());
        AqualityServices.getLogger().info("API tests count: " + apiTests.size());

        AqualityServices.getLogger().info(String.format("3.1. Check that tests are sorted by %s descending.", TestDataReader.getTestData().getTestsSortedBy()));
        List<LocalDateTime> startTimes = uiTests.stream().map(TestInfo::getStartTime).toList();
        List<LocalDateTime> sortedStartTimes = startTimes.stream().sorted(Comparator.reverseOrder()).toList();
        Assert.assertEquals(startTimes, sortedStartTimes,
                String.format("Tests should be sorted by %s in descending order", TestDataReader.getTestData().getTestsSortedBy()));

        uiTests.forEach(uiTest -> {
            boolean found = apiTests.stream().anyMatch(apiTest -> apiTest.matches(uiTest));
            if (!found) {
                AqualityServices.getLogger().info("UI test not matched: name='" + uiTest.getName()
                        + "' method='" + uiTest.getMethod()
                        + "' status='" + uiTest.getStatus()
                        + "' start='" + uiTest.getStartTime()
                        + "' end='" + uiTest.getEndTime()
                        + "' duration='" + uiTest.getDuration() + "'");
            }
            Assert.assertTrue(found,
                    String.format("Test '%s' from UI not found in API response", uiTest.getName()));
        });
    }
}
