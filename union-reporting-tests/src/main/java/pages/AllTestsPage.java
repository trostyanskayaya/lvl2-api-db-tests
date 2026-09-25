package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import dto.TestInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.enums.TableHeader;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class AllTestsPage extends Form {
    private final ILink home = getElementFactory()
            .getLink(By.xpath("//a[@href='/web/projects']"), "Home");
    private final ILink allRunningTests = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'allTests')]"),
                    "All running tests");
    private final ILink sessionList = getElementFactory()
            .getLink(By.xpath("//li[@role='presentation']//a[contains(@href,'sessions')]"),
                    "Session List");
    private final ILabel firstTestRow = getElementFactory()
            .getLabel(By.xpath("//table[@class='table']//tr[td]"),
                    "First test row");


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

    private String getColumnValue(List<WebElement> cells,
                                  Map<TableHeader, Integer> columns, TableHeader header) {
        return cells.get(columns.get(header)).getText();
    }

    public List<TestInfo> getTests() {
        firstTestRow.state().waitForDisplayed();
        Map<TableHeader, Integer> columns = new EnumMap<>(TableHeader.class);
        for (TableHeader header : TableHeader.values()) {
            int index = AqualityServices.getBrowser().getDriver()
                    .findElements(By.xpath(String.format(
                            "//table[@class='table']//th[contains(text(),'%s')]/preceding-sibling::th",
                            header.getValue())))
                    .size();
            columns.put(header, index);
        }
        List<WebElement> rows = AqualityServices.getBrowser().getDriver()
                .findElements(By.xpath("//table[@class='table']//tr[td]"));
        AqualityServices.getLogger().info("Rows found: " + rows.size());

        return rows.stream().map(row -> {
            List<WebElement> cells = row.findElements(By.xpath("./td"));
            return new TestInfo(
                    getColumnValue(cells, columns, TableHeader.TEST_NAME),
                    getColumnValue(cells, columns, TableHeader.TEST_METHOD),
                    getColumnValue(cells, columns, TableHeader.LATEST_TEST_RESULT),
                    getColumnValue(cells, columns, TableHeader.LATEST_TEST_START_TIME),
                    getColumnValue(cells, columns, TableHeader.LATEST_TEST_END_TIME),
                    getColumnValue(cells, columns, TableHeader.LATEST_TEST_DURATION)
            );
        }).toList();
    }

    public void clickHomeLink() {
        home.click();
    }
}
