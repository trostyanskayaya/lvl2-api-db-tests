package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DiskMainPage extends Form {
    private final IButton loginBtn = getElementFactory().getButton(By.xpath(
            "//header//a[contains(@href,'passport.yandex.ru/auth')]"),
            "Login");

    public DiskMainPage() {
        super(By.xpath("//header//a[contains(@href,'passport.yandex.ru/auth')]"), "Disk Main Page");
    }

    public void clickLogin() {
        loginBtn.click();
    }
}
