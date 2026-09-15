package base;

import aquality.selenium.browser.AqualityServices;
import db.entities.TestEntity;
import db.repositories.TestRep;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.TestEntityUtil;

import java.util.List;

public abstract class CopiesBase extends DbBase {
    protected List<TestEntity> copiedTests;
    protected List<TestEntity> tests;
    protected final TestRep testRep = new TestRep();

    @BeforeMethod
    public void setUpCopies() {
        AqualityServices.getLogger().info("Looking for tests with identical digits in id");
        tests = testRep.findWithIdenticalDigitsTogetherInId();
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
            AqualityServices.getLogger().info(String.format("deleting copied tests %d", copiedTests.size()));
            copiedTests.forEach(testRep::delete);
        }
    }
}
