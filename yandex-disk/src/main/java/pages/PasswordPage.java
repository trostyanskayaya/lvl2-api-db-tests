package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class PasswordPage extends Form {
    private final ITextBox passwordField = getElementFactory().getTextBox(
            By.xpath("//input[@autocomplete='current-password']"), "Password field");
    private final IButton nextButton = getElementFactory().getButton(
            By.xpath("//button[@data-testid='password-next']"), "Next");

    public PasswordPage() {
        super(By.xpath("//form[@data-testid='page-password']"), "Password page");
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickNext() {
        nextButton.click();
    }
}
