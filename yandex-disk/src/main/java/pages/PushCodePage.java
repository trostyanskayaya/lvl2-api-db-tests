package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class PushCodePage extends Form {
    private final IButton loginWithPasswordButton = getElementFactory().getButton(
            By.xpath("//button[@data-testid='password-btn']"), "Login with password");

    public PushCodePage() {
        super(By.xpath("//form[@data-testid='page-push-code']"), "Push Code Page");
    }

    public void clickLoginWithPassword() {
        loginWithPasswordButton.click();
    }
}
