package elements;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TableElement {
    private static final String HEADERS_XPATH = ".//th";
    private static final String ROWS_XPATH = ".//tr[td]";
    private static final String CELLS_XPATH = "./td";
    private final ILabel tableLabel;

    public TableElement(By locator, String name) {
        this.tableLabel = AqualityServices.getElementFactory().getLabel(locator, name);
    }

    private Map<String, Integer> getColumnIndexes() {
        List<WebElement> headers = tableLabel.getElement().findElements(By.xpath(HEADERS_XPATH));
        Map<String, Integer> columns = new HashMap<>();
        for (int i = 0; i < headers.size(); i++) {
            columns.put(headers.get(i).getText(), i);
        }
        return columns;
    }

    public <T> List<T> getRows(RowMapper<T> mapper) {
        tableLabel.state().waitForDisplayed();
        AqualityServices.getConditionalWait().waitFor(() ->
                !AqualityServices.getBrowser().getDriver().findElements(By.xpath(ROWS_XPATH)).isEmpty());
        Map<String, Integer> columns = getColumnIndexes();
        List<WebElement> rows = tableLabel.getElement().findElements(By.xpath(ROWS_XPATH));
        return rows.stream()
                .map(row -> {
                    List<WebElement> cells = row.findElements(By.xpath(CELLS_XPATH));
                    Map<String, String> rowData = new HashMap<>();
                    columns.forEach((header, index) -> rowData.put(header, cells.get(index).getText()));
                    return mapper.map(rowData);
                }).toList();
    }
}
