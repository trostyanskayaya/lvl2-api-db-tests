package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.DragAndDropUtil;
import utils.JsUtil;
import utils.enums.JsScript;

public class DiskPage extends Form {
    private final ILabel trashItem = getElementFactory().getLabel(By.id("/trash"), "Trash");
    private final IButton sortButton = getElementFactory().getButton(
            By.xpath("//button[@aria-multiselectable='true']"), "Sort button");
    private final ILabel filesMenuItem = getElementFactory().getLabel(
            By.id("/disk"), "Files menu item");
    private final ILabel sortOption = getElementFactory().getLabel(
            By.xpath("//*[@role='group']//*[@aria-selected='false']"), "Sort option");

    public DiskPage() {
        super(By.xpath("//a[@data-testid='orb-service-header']"), "Disk Page");
    }

    private ILabel getFileRow(String fileName) {
        return getElementFactory().getLabel(
                By.xpath(String.format("//*[@aria-label='%s']/ancestor::*[@role='row']", fileName)), fileName);
    }

    public boolean isFilePresent(String fileName) {
        return getFileRow(fileName).state().waitForDisplayed();
    }

    public boolean isFileAbsent(String fileName) {
        return getFileRow(fileName).state().waitForNotDisplayed();
    }

    public void openFile(String fileName) {
        getFileRow(fileName).getMouseActions().doubleClick();
    }

    public void dragFileToTrash(String fileName) {
        ILabel file = getFileRow(fileName);
        file.state().waitForDisplayed();
        trashItem.state().waitForDisplayed();
        JsUtil.executeScript(JsScript.SCROLL_TO_CENTER, trashItem.getElement());
        DragAndDropUtil.dragAndDropSteps(file.getElement(), trashItem.getElement());
    }

    public void clickFiles() {
        filesMenuItem.click();
    }

    public void clickTrash() {
        trashItem.click();
    }

    public void refreshFilesListSorted() {
        sortButton.click();
        sortOption.click();
        sortButton.click();
    }

}
