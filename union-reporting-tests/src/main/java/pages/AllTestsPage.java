package pages;

import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import dto.TestInfo;
import elements.TableElement;
import org.openqa.selenium.By;
import utils.enums.TableHeader;

import java.util.List;

public class AllTestsPage extends Form {
    private final ILink home = getElementFactory()
            .getLink(By.xpath("//a[@href='/web/projects']"), "Home");
    private final ILink allRunningTests = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'allTests')]"),
                    "All running tests");
    private final ILink sessionList = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'sessions')]"),
                    "Session List");
    private final TableElement testsTable = new TableElement(
            By.xpath("//table[@class='table']"), "Tests table");

    public AllTestsPage(int projectId, String projectName) {
        super(By.xpath(String.format("//a[@href='allTests?projectId=%d']", projectId)),
                String.format("All Tests Page (ID: %d, Name: %s)", projectId, projectName));
    }

    public void clickAllRunningTestsTab() {
        allRunningTests.click();
    }

    public void clickTest(String testId) {
        getElementFactory().getLink(
                By.xpath(String.format("//a[@href='testInfo?testId=%s']", testId)),
                String.format("Test : %s", testId)).click();
    }

    public void clickSessionList() {
        sessionList.click();
    }

    public List<TestInfo> getTests() {
        return testsTable.getRows(row -> new TestInfo(
                row.get(TableHeader.TEST_NAME.getValue()),
                row.get(TableHeader.TEST_METHOD.getValue()),
                row.get(TableHeader.LATEST_TEST_RESULT.getValue()),
                row.get(TableHeader.LATEST_TEST_START_TIME.getValue()),
                row.get(TableHeader.LATEST_TEST_END_TIME.getValue()),
                row.get(TableHeader.LATEST_TEST_DURATION.getValue())
        ));
    }

    public void clickHomeLink() {
        home.click();
    }
}
