package tests;

import aquality.selenium.browser.AqualityServices;
import base.CopiesBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.MockUtil;
import utils.TestEntityUtil;

public class TestDataProcessingTest extends CopiesBase {
    private SoftAssert softAssert;

    @Test
    public void testDataProcessingTest() {
        Assert.assertFalse(tests.isEmpty(), "the required tests were not found in db");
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

        AqualityServices.getLogger().info("Mock tests");
        MockUtil.mockTests(copiedTests);
        AqualityServices.getLogger().info("Updating tests in DB");
        copiedTests = copiedTests.stream().map(testRep::update).toList();
        copiedTests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Updated test: %s", TestEntityUtil.toString(test))));
    }
}
