package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import dto.TestInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.enums.TableHeader;

import java.util.List;
import java.util.stream.Collectors;

public class AllTestsPage extends Form {
    private final ILink home = getElementFactory()
            .getLink(By.xpath("//a[@href='/web/projects']"), "Home");
    private final ILink allRunningTests = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'allTests')]"), "All running tests");
    private final ILink sessionList = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'sessions')]"), "Session List");


    public AllTestsPage(int projectId, String projectName) {
        super(By.xpath("//a[contains(@href, 'projectId=" + projectId + "')]"),
                "All Tests Page (ID: " + projectId + ", Name: " + projectName + ")");
    }

    public void clickAllRunningTestsTab() {
        allRunningTests.click();
    }

    public void clickSessionList() {
        sessionList.click();
    }

    private String getColumnValue(WebElement row, TableHeader header) {
        int columnIndex = AqualityServices.getBrowser().getDriver()
                .findElements(By.xpath(String.format(
                        "//table[@class='table']//th[contains(text(),'%s')]/preceding-sibling::th",
                        header.getValue())))
                .size() + 1;
        return row.findElement(By.xpath(String.format(".//td[%d]", columnIndex))).getText();
    }

    public List<TestInfo> getTests() {
        getElementFactory().getLabel(
                        By.xpath("//table[@class='table']//tr[td]"), "First test row")
                .state().waitForDisplayed();
        List<WebElement> rows = AqualityServices.getBrowser().getDriver()
                .findElements(By.xpath("//table[@class='table']//tr[td]"));
        AqualityServices.getLogger().info("Rows found: " + rows.size());

        return rows.stream().map(row -> new TestInfo(
                getColumnValue(row, TableHeader.TEST_NAME),
                getColumnValue(row, TableHeader.TEST_METHOD),
                getColumnValue(row, TableHeader.LATEST_TEST_RESULT),
                getColumnValue(row, TableHeader.LATEST_TEST_START_TIME),
                getColumnValue(row, TableHeader.LATEST_TEST_END_TIME),
                getColumnValue(row, TableHeader.LATEST_TEST_DURATION)
        )).collect(Collectors.toList());
    }

    public void clickHomeLink() {
        home.click();
    }
}
