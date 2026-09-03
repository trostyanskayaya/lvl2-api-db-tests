package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class CookiesForm extends Form {
    private final IButton acceptBtn = getElementFactory().getButton(By.xpath("//button[text()='Not really, no']"), "Not really, no");

    public CookiesForm() {
        super(By.xpath("//div[@class='cookies']"), "Cookies Form");
    }

    public void accept() {
        acceptBtn.click();
    }

}
