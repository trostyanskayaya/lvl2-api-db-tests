package pages;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.StringUtil;
import utils.enums.Attributes;

public class ProjectsPage extends Form {
    private final ILabel footer = getElementFactory().getLabel(
            By.xpath("//footer//span"), "Footer version");

    public ProjectsPage() {
        super(By.xpath("//button[@data-target='#addProject']"), "Projects Page");
    }

    public int getFooterVersion() {
        return StringUtil.extractNumber(footer.getText());
    }

    private ILink getProjectLink(String projectName) {
        return getElementFactory().getLink(
                By.xpath(String.format("//a[text()='%s']", projectName)), projectName);
    }

    public int getProjectId(String projectName) {
        String search = getProjectLink(projectName).getAttribute(Attributes.SEARCH.getValue());
        return StringUtil.extractNumber(search);
    }

    public void clickProject(String projectName) {
        getProjectLink(projectName).click();
    }
}
