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
import org.testng.asserts.SoftAssert;
import pages.AddProjectPage;
import pages.AllTestsPage;
import pages.ProjectsPage;
import pages.TestInfoPage;
import utils.ApiResponse;
import utils.JsonParser;
import utils.readers.TestDataReader;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;

public class ReportingTest extends TestBase {
    private static final String TOKEN_COOKIE = "token";
    private static final String DATE_FORMATTER = "yyyy-MM-dd HH:mm:ss.S";
    SoftAssert softAssert;

    @Test
    public void reportingEndToEndTest() {
        AqualityServices.getLogger().info("1. Get a token according to the option number via the API.");
        String token = ReportingApi.getToken(
                TestDataReader.getTestData().getVariant()).getBody();
        Assert.assertNotNull(token, "Token should not be null");

        AqualityServices.getLogger().info("2. Use cookies to transmit the generated token.");
        AqualityServices.getBrowser().getDriver().manage().addCookie(
                new org.openqa.selenium.Cookie(TOKEN_COOKIE, token));
        AqualityServices.getBrowser().refresh();

        ProjectsPage projectsPage = new ProjectsPage();
        Assert.assertTrue(projectsPage.state().waitForDisplayed(),
                String.format("%s is not opened", projectsPage.getName()));
        Assert.assertEquals(projectsPage.getFooterVersion(),
                TestDataReader.getTestData().getVariant(),
                "Footer version should match variant");

        AqualityServices.getLogger().info("3. Go to the project page. Get the list of tests via API.");
        int projectId = projectsPage.getProjectId(TestDataReader.getTestData().getProjectName());
        projectsPage.clickProject(TestDataReader.getTestData().getProjectName());

        AllTestsPage allTestsPage = new AllTestsPage(projectId, TestDataReader.getTestData().getProjectName());
        Assert.assertTrue(allTestsPage.state().waitForDisplayed(),
                String.format("%s is not opened", allTestsPage.getName()));

        ApiResponse<String> testsResponse = ReportingApi.getTestsJson(projectId);
        Assert.assertEquals(testsResponse.getStatusCode(), HttpStatus.SC_OK,
                String.format("Status code should be %d", HttpStatus.SC_OK));

        List<TestInfoApi> apiTests = JsonParser.parseList(testsResponse.getBody(), new TypeReference<>() {});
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

        AqualityServices.getLogger().info("4.1. Return to the project page");
        allTestsPage.clickHomeLink();
        Assert.assertTrue(projectsPage.state().waitForDisplayed(),
                String.format("%s is not opened", projectsPage.getName()));

        AqualityServices.getLogger().info("4.2. Click on +Add");
        String homeTab = AqualityServices.getBrowser().tabs().getCurrentTabHandle();
        projectsPage.clickAddButton();
        AqualityServices.getBrowser().tabs().switchToLastTab();

        AqualityServices.getLogger().info("4.3. In a new tab, enter the project name and save.");
        AddProjectPage addProjectPage = new AddProjectPage();
        Assert.assertTrue(addProjectPage.state().waitForDisplayed(),
                String.format("%s is not opened", addProjectPage.getName()));
        String projectName = TestDataReader.getTestData().getMyTestName() + "_" + System.currentTimeMillis();
        addProjectPage.enterProjectName(projectName);
        addProjectPage.clickSaveProject();
        String assertSuccess = addProjectPage.getAssertSuccess();
        Assert.assertTrue(assertSuccess.contains(projectName),
                String.format("Success message should contain the project name: %s", projectName));

        AqualityServices.getLogger().info("4.4. Close the tab");
        AqualityServices.getBrowser().tabs().closeTab();
        softAssert = new SoftAssert();
        softAssert.assertTrue(addProjectPage.state().waitForNotDisplayed(),
                String.format("%s is opened", addProjectPage.getName()));
        AqualityServices.getBrowser().tabs().switchToTab(homeTab);
        softAssert.assertTrue(projectsPage.state().waitForDisplayed(),
                String.format("%s is not opened", projectsPage.getName()));
        softAssert.assertAll();

        AqualityServices.getLogger().info("4.5. Refresh the page");
        AqualityServices.getBrowser().refresh();
        Assert.assertTrue(projectsPage.getProjectLink(projectName).state().waitForDisplayed(),
                String.format("Project '%s' should be displayed in the list after refresh", projectName));

        AqualityServices.getLogger().info("5.1. Go to the page of the created project.");
        int newProjectId = projectsPage.getProjectId(projectName);
        projectsPage.clickProject(projectName);
        AllTestsPage newProjectTests = new AllTestsPage(newProjectId, projectName);
        Assert.assertTrue(newProjectTests.state().waitForDisplayed(),
                String.format("%s is not opened", newProjectTests.getName()));

        AqualityServices.getLogger().info("5.2. Add a test via API.");

        ApiResponse<String> putResponse = ReportingApi.putTest(SID, projectName, testName, methodName, ENV, startTime);
        Assert.assertEquals(putResponse.getStatusCode(), HttpStatus.SC_OK,
                String.format("Status code should be %d", HttpStatus.SC_OK));
        String testId = putResponse.getBody();

        String logContent;
        try {
            logContent = java.nio.file.Files.readString(
                    java.nio.file.Path.of("logs/" + methodName + ".log"));
        } catch (IOException ioException) {
            logContent = "Failed to read log file";
        }
        ApiResponse<String> logResponse = ReportingApi.putLog(testId, logContent, false);
        Assert.assertEquals(logResponse.getStatusCode(), HttpStatus.SC_OK,
                String.format("Status code should be %d", HttpStatus.SC_OK));

        byte[] screenshot = AqualityServices.getBrowser().getScreenshot();
        String screenshotBase64 = java.util.Base64.getEncoder().encodeToString(screenshot);
        ApiResponse<String> attachResponse =
                ReportingApi.putAttachment(testId, screenshotBase64, "image/png");
        Assert.assertEquals(attachResponse.getStatusCode(), HttpStatus.SC_OK,
                String.format("Status code should be %d", HttpStatus.SC_OK));

        newProjectTests.clickSessionList();
        newProjectTests.clickAllRunningTestsTab();
        List<TestInfo> newUiTests = newProjectTests.getTests();
        boolean found = newUiTests.stream().anyMatch(uiTest ->
                uiTest.getName().equals(testName)
                && uiTest.getMethod().equals(methodName)
                && uiTest.getStartTime().equals(startTime));
        Assert.assertTrue(found, String.format("Test '%s' with method '%s' not found in UI", testName, methodName));

        TestInfo displayedTest = newUiTests.stream()
                .filter(uiTest -> uiTest.getName().equals(testName)
                        && uiTest.getMethod().equals(methodName)
                        && uiTest.getStartTime().equals(startTime))
                .findFirst()
                .orElseThrow();

        AqualityServices.getLogger().info("6. Go to the test page.");
        newProjectTests.clickTest(testId);
        TestInfoPage testInfoPage = new TestInfoPage(testName);
        Assert.assertTrue(testInfoPage.state().waitForDisplayed(),
                String.format("%s is not opened", testInfoPage.getName()));

        softAssert = new SoftAssert();
        softAssert.assertEquals(testInfoPage.getProjectName(), projectName, "Project name should match");
        softAssert.assertEquals(testInfoPage.getTestName(), testName, "Test name should match");
        softAssert.assertEquals(testInfoPage.getMethodName(), methodName, "Method name should match");
        softAssert.assertEquals(testInfoPage.getStatus(), displayedTest.getStatus(), "Status should match");
        softAssert.assertTrue(testInfoPage.getStartTime().contains(
                        startTime.format(DateTimeFormatter.ofPattern(DATE_FORMATTER))),
                "Start time should match");
        softAssert.assertEquals(testInfoPage.getEndTime(), displayedTest.getEndTime(), "End time should match");
        softAssert.assertEquals(testInfoPage.getDuration(), displayedTest.getDuration(), "Duration should match");
        softAssert.assertEquals(testInfoPage.getEnvironment(), ENV, "Environment should match");
        softAssert.assertEquals(testInfoPage.getAttachmentBase64(), screenshotBase64, "Screenshot should match");
        softAssert.assertAll();
    }
}
