package pages;

import org.openqa.selenium.By;

public class MainForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='login-form']");

    public MainForm() {
        super(PAGE_LOCATOR, "Главная страница - форма регистрации");
    }

}
