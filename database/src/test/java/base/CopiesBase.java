package base;

import aquality.selenium.browser.AqualityServices;
import db.entities.TestEntity;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.TestEntityUtil;

import java.util.List;

public abstract class CopiesBase extends DbBase {
    protected List<TestEntity> copiedTests;
    protected List<TestEntity> tests;

    @BeforeMethod
    public void setUpCopies() {
        AqualityServices.getLogger().info("Looking for tests with identical digits in id");
        tests = getDbManager().findTestsWithIdenticalDigitsTogetherInId();
        AqualityServices.getLogger().info(String.format("Found %d tests", tests.size()));
        tests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Found test: %s", TestEntityUtil.toString(test))));

        AqualityServices.getLogger().info("Copying tests");
        copiedTests = getDbManager().getCopyTests(tests);

        copiedTests.forEach(test -> AqualityServices.getLogger().info(
                String.format("Copied test: %s", TestEntityUtil.toString(test))));
    }

    @AfterMethod(alwaysRun = true)
    public void deleteCopies() {
        if (copiedTests != null) {
            AqualityServices.getLogger().info(String.format("deletingg copied tests %d", copiedTests.size()));
            getDbManager().deleteTests(copiedTests);
        }
    }
}
