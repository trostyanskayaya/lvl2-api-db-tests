package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class HelpForm extends Form {
    private final IButton sendToBottomBtn = getElementFactory()
            .getButton(By.xpath("//button[contains(@class,'help-form__send-to-bottom-button')]"), "Send to bottom");
    private final ILabel helpFormTitle = getElementFactory()
            .getLabel(By.xpath("//*[@class='help-form__title']"), "Help Form Title");

    public HelpForm() {
        super(By.xpath("//div[contains(@class,'help-form')]"), "Help Form");
    }

    public void hideHelpForm() {
        sendToBottomBtn.click();
    }

    public boolean isHidden() {
        return helpFormTitle.state().waitForNotDisplayed();
    }

}
