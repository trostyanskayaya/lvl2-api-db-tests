package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;

public abstract class BaseForm {
    private final ILabel pageLocator;
    private final String pageName;

    protected BaseForm(By locator, String pageName) {
        this.pageLocator = AqualityServices.getElementFactory().getLabel(locator, pageName);
        this.pageName = pageName;
    }

    public boolean isPageLoaded() {
        return pageLocator.state().waitForDisplayed();
    }

    public String getPageName() {
        return pageName;
    }
}
