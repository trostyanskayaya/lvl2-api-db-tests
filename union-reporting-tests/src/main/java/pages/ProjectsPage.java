package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.StringUtil;
import utils.enums.Attributes;

public class ProjectsPage extends Form {
    private final ILabel footer = getElementFactory().getLabel(
            By.xpath("//footer//span"), "Footer version");
    private final IButton addBtn = getElementFactory().getButton(
            By.linkText("+Add"), "Add");

    public ProjectsPage() {
        super(By.xpath("//*[contains(., 'Available projects')]"), "Projects Page");
    }

    public int getFooterVersion() {
        return StringUtil.extractNumber(footer.getText());
    }

    private ILink getProjectLink(String projectName) {
        return getElementFactory().getLink(
                By.xpath(String.format("//a[text()='%s']", projectName)), projectName);
    }

    public boolean isProjectDisplayed(String projectName) {
        return getProjectLink(projectName).state().waitForDisplayed();
    }

    public int getProjectId(String projectName) {
        String search = getProjectLink(projectName).getAttribute(Attributes.SEARCH.getValue());
        return StringUtil.extractNumber(search);
    }

    public void clickProject(String projectName) {
        getProjectLink(projectName).click();
    }

    public void clickAddButton(){
        addBtn.click();
    }
}
