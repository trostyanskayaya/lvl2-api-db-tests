package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILink;
import org.openqa.selenium.By;

public class HomePage extends BaseForm {
    private static final By PAGE_LOCATOR = By.cssSelector("a.start__link");
    private final ILink hereLink = AqualityServices.getElementFactory()
            .getLink(PAGE_LOCATOR, "HERE link");



    public HomePage() {
        super(PAGE_LOCATOR, "HomePage");
    }

    public void clickHereLink() {
        hereLink.click();
    }
}
