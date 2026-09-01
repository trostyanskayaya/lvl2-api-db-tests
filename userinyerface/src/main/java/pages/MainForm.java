package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import org.openqa.selenium.By;

public class MainForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='login-form']");
    private static final By EMAIL_INPUT = By.xpath("//input[@placeholder='Your email']");
    private static final By DOMAIN_INPUT = By.xpath("//input[@placeholder='Domain']");
    private static final By PASSWORD_INPUT = By.xpath("//input[@placeholder='Choose Password']");
    private static final By DROPDOWN_DOMAIN = By.xpath("//*[@class='dropdown__field']");
    private static final By NEXT_BUTTON = By.xpath("//a[text()='Next']");
    private static final By CHECKBOX = By.xpath("//label[@for='accept-terms-conditions']");

    private static final String dropdownItem = "//div[contains(@class,'dropdown__list-item') and text()='%s']";

    private final ITextBox domainInput = AqualityServices.getElementFactory().getTextBox(DOMAIN_INPUT, "Domain");
    private final ITextBox emailInput = AqualityServices.getElementFactory().getTextBox(EMAIL_INPUT, "Email");
    private final ITextBox passwordInput = AqualityServices.getElementFactory().getTextBox(PASSWORD_INPUT, "Password");
    private final ITextBox dropdown = AqualityServices.getElementFactory().getTextBox(DROPDOWN_DOMAIN, "Dropdown");
    private final IButton nextBtn = AqualityServices.getElementFactory().getButton(NEXT_BUTTON, "Next Button");
    private final ICheckBox checkBox = AqualityServices.getElementFactory().getCheckBox(CHECKBOX, "Checkbox accept-terms-conditions");


    public MainForm() {
        super(PAGE_LOCATOR, "Главная страница - форма регистрации");
    }

    public void enterEmail(String email) {
        emailInput.clearAndType(email);
    }

    public void enterDomain(String domain) {
        domainInput.clearAndType(domain);
    }

    public void enterPassword(String password) {
        passwordInput.clearAndType(password);
    }

    public void clickDropdownDomain() {
        dropdown.click();
    }

    public void clickNext() {
        nextBtn.click();
    }

    public void selectDomain(String domain) {
        By itemDomain = By.xpath(String.format(dropdownItem, domain));
        ILabel item = AqualityServices.getElementFactory().getLabel(itemDomain, domain);
        item.getJsActions().scrollIntoView();
        item.click();
    }

    public void acceptTerms() {
        if (!checkBox.isChecked()) {
            checkBox.click();
        }
    }
}
