package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class WebauthnPage extends Form {
    private final IButton remindLaterBtn = getElementFactory().getButton(
            By.xpath("//button[@data-testid='webauthn-reg-later-button']"), "Remind later");

    public WebauthnPage() {
        super(By.xpath("//*[@data-testid='page-webauthn-reg-start']"), "Webauthn Page");
    }

    public void clickRemindLater() {
        remindLaterBtn.click();
    }
}
