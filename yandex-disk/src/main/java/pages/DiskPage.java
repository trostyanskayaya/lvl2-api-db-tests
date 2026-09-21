package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.JsUtil;
import utils.readers.TestDataReader;

public class DiskPage extends Form {
    private final ILabel trashItem = getElementFactory().getLabel(By.id("/trash"), "Trash");
    private final String FILE_LOCATOR = "//*[@aria-label='%s']/ancestor::*[@role='row']";
    private final String FILE_IMG_LOCATOR = "//img[contains(@src,'filename=%s')]";
    private final IButton sortButton = getElementFactory().getButton(
            By.xpath("//button[@aria-multiselectable='true']"), "Sort button");
    private final ILabel filesMenuItem = getElementFactory().getLabel(
            By.id("/disk"), "Files menu item");

    public DiskPage() {
        super(By.xpath("//a[@data-testid='orb-service-header']"), "Disk Page");
    }

    public boolean isFilePresent(String fileName) {
        return getElementFactory().getLabel(By.xpath(String.format(FILE_LOCATOR, fileName)), fileName)
                .state().waitForDisplayed();
    }

    public boolean isFileAbsent(String fileName) {
        return getElementFactory().getLabel(By.xpath(String.format(FILE_LOCATOR, fileName)), fileName)
                .state().waitForNotDisplayed();
    }

    public void openFile(String fileName) {
        getElementFactory().getLabel(By.xpath(String.format(FILE_LOCATOR, fileName)), fileName)
                .getMouseActions().doubleClick();
    }

    public void dragFileToTrash(String fileName) {
        ILabel file = getElementFactory().getLabel(By.xpath(
                String.format(FILE_LOCATOR, fileName)), fileName);
        file.state().waitForDisplayed();
        trashItem.state().waitForDisplayed();
        JsUtil.executeScript("scrollToCenter.js", trashItem.getElement());
        WebElement fileElement = file.getElement();
        WebElement trashElement = trashItem.getElement();
        int startX = fileElement.getLocation().getX() + fileElement.getSize().getWidth() / 2;
        int startY = fileElement.getLocation().getY() + fileElement.getSize().getHeight() / 2;
        int endX = trashElement.getLocation().getX() + trashElement.getSize().getWidth() / 2;
        int endY = trashElement.getLocation().getY() + trashElement.getSize().getHeight() / 2;

        Actions actions = new Actions(AqualityServices.getBrowser().getDriver());
        actions.moveToElement(fileElement).clickAndHold();

        int steps = TestDataReader.getTestData().getSteps();
        for (int i = 1; i <= steps; i++) {
            int x = startX + (endX - startX) * i / steps;
            int y = startY + (endY - startY) * i / steps;
            actions.moveByOffset(x - (startX + (endX - startX) * (i-1) / steps),
                            y - (startY + (endY - startY) * (i-1) / steps));
        }
        actions.release().perform();

    }

    public void clickFiles() {
        filesMenuItem.click();
    }

    public void clickTrash() {
        trashItem.click();
    }

    public void refreshFilesListSorted() {
        sortButton.click();
        getElementFactory().getLabel(
                By.xpath("//*[@role='group']//*[@aria-selected='false']"), "Sort option").click();
        sortButton.click();

    }

}
