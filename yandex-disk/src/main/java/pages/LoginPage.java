package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class LoginPage extends Form {
    private final ITextBox loginField = getElementFactory().getTextBox(By.xpath(
            "//input[@autocomplete='username']"),
            "Login");
    private final IButton nextBtn = getElementFactory().getButton(By.xpath(
            "//button[@data-testid='add-user-next']"),
            "Next");

    public LoginPage() {
        super(By.xpath("//form[@data-testid='page-add-user']"), "Login Page");
    }

    public void enterLogin(String username) {
        loginField.sendKeys(username);
    }

    public void clickNext() {
        nextBtn.click();
    }
}
