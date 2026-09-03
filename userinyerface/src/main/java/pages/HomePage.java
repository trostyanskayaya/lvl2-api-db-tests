package pages;

import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class HomePage extends Form {
    private static final By PAGE_LOCATOR = By.cssSelector("a.start__link");
    private final ILink hereLink = getElementFactory().getLink(PAGE_LOCATOR, "HERE");

    public HomePage() {
        super(PAGE_LOCATOR, "HomePage");
    }

    public void clickHereLink() {
        hereLink.click();
    }
}
