package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.interfaces.IButton;
import org.openqa.selenium.By;

public class CookiesForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//div[@class='cookies']");
    private static final By ACCEPT_BUTTON = By.xpath("//button[text()='Not really, no']");

    private final IButton acceptBtn = AqualityServices.getElementFactory().getButton(ACCEPT_BUTTON, "Not really, no");

    public CookiesForm() {
        super(PAGE_LOCATOR, "Cookies Form");
    }

    public void accept() {
        acceptBtn.click();
    }

    public boolean isClosed() {
        return !AqualityServices.getElementFactory().getLabel(PAGE_LOCATOR, "Cookies Form",
                        ElementState.EXISTS_IN_ANY_STATE).state().isDisplayed();
    }
}
