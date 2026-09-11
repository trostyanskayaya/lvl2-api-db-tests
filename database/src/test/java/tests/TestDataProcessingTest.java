package tests;

import aquality.selenium.browser.AqualityServices;
import base.CopiesBase;
import db.entities.TestEntity;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.MockUtil;
import utils.TestEntityUtil;

import java.util.List;

public class TestDataProcessingTest extends CopiesBase {
    private SoftAssert softAssert;

    @Test
    public void testDataProcessingTest() {
        AqualityServices.getLogger().info("Looking for tests with identical digits in id");
        List<TestEntity> tests = getDbManager().findTestsWithIdenticalDigitsTogetherInId();
        Assert.assertFalse(tests.isEmpty(), "the required tests were not found in db");
        AqualityServices.getLogger().info(String.format("Found %d tests", tests.size()));
        tests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Found test: %s", TestEntityUtil.toString(test))));

        AqualityServices.getLogger().info("Copying tests");
        copiedTests = getDbManager().getCopyTests(tests);
        Assert.assertEquals(copiedTests.size(), tests.size(), "Not all tests were copied");
        softAssert = new SoftAssert();
        for (int i = 0; i < copiedTests.size(); i++) {
            AqualityServices.getLogger().info(String.format("Verifying copy %d", i + 1));
            softAssert.assertTrue(TestEntityUtil.contentEquals(copiedTests.get(i), tests.get(i)),
                    "Copy content does not match original");
            softAssert.assertEquals(copiedTests.get(i).getProject().getName(),
                    getDbManager().getProject().getName(),
                    String.format("Project name does not match original %d", i));
            softAssert.assertEquals(copiedTests.get(i).getAuthor().getName(),
                    getDbManager().getAuthor().getName(),
                    String.format("Author name does not match original %d", i));
        }
        softAssert.assertAll();
        copiedTests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Copied test: %s", TestEntityUtil.toString(test))));

        AqualityServices.getLogger().info("Mocking tests");
        MockUtil.mockTests(copiedTests);
        AqualityServices.getLogger().info("Updating tests in DB");
        copiedTests = getDbManager().updateTests(copiedTests);
        copiedTests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Updated test: %s", TestEntityUtil.toString(test))));
    }
}
