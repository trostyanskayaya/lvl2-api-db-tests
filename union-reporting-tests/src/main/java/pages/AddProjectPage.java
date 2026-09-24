package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class AddProjectPage extends Form {
    private final ITextBox projectName = getElementFactory().getTextBox(
            By.id("projectName"), "Project name");
    private final IButton saveProject = getElementFactory().getButton(
            By.xpath("//*[@type='submit']"), "Save project");
    private final ILabel assertSuccess = getElementFactory().getLabel(
            By.xpath("//*[contains(@class,'alert-success')]"), "Assert success");

    public AddProjectPage() {
        super(By.id("addProjectForm"), "Add Project Page");
    }

    public void enterProjectName(String name) {
        projectName.sendKeys(name);
    }

    public void clickSaveProject() {
        saveProject.click();
    }

    public String getAssertSuccess() {
        return assertSuccess.getText();
    }
}
