package pages;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DiskPage extends Form {
    public DiskPage() {
        super(By.xpath("//a[@data-testid='orb-service-header']"), "Disk Page");
    }

    public boolean isFilePresent(String fileName) {
        return getElementFactory().getLabel(By.xpath(String.format("//*[@aria-label='%s']", fileName)), fileName)
                .state().waitForDisplayed();
    }

    public boolean isFileAbsent(String fileName) {
        return getElementFactory().getLabel(By.xpath(String.format("//*[@aria-label='%s']", fileName)), fileName)
                .state().waitForNotDisplayed();
    }

    public void openFile(String fileName) {
        getElementFactory().getLabel(By.xpath(String.format("//*[@aria-label='%s']", fileName)), fileName)
                .getMouseActions().doubleClick();
    }
}
