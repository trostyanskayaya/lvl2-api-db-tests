package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;

public class HelpForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//div[contains(@class,'help-form')]");
    private static final By SEND_TO_BOTTOM_BUTTON = By.xpath(
            "//button[contains(@class,'help-form__send-to-bottom-button')]");
    private static final By HELP_FORM_TITLE = By.xpath("//*[@class='help-form__title']");

    private final IButton sendToBottomBtn = AqualityServices.getElementFactory()
            .getButton(SEND_TO_BOTTOM_BUTTON, "Send to bottom");
    private final ILabel helpFormTitle = AqualityServices.getElementFactory()
            .getLabel(HELP_FORM_TITLE, "Help Form Title");

    public HelpForm() {
        super(PAGE_LOCATOR, "Help Form");
    }

    public void hideHelpForm() {
        sendToBottomBtn.click();
    }

    public boolean isHidden() {
        return helpFormTitle.state().waitForNotDisplayed();
    }

}
