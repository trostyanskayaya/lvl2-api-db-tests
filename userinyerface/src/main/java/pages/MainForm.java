package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.RandomUtil;
import utils.readers.TestDataReader;

import java.util.ArrayList;
import java.util.List;

public class MainForm extends Form {
    private final By DROPDOWN_ITEM = By.xpath("//*[@class='dropdown__list-item']");
    private final By CHECKBOX = By.xpath("//label[@for='accept-terms-conditions']");

    private final ITextBox domainInput = getElementFactory().getTextBox(By.xpath("//input[@placeholder='Domain']"), "Domain");
    private final ITextBox emailInput = getElementFactory().getTextBox(By.xpath("//input[@placeholder='Your email']"), "Email");
    private final ITextBox passwordInput = getElementFactory().getTextBox(By.xpath("//input[@placeholder='Choose Password']"), "Password");
    private final ITextBox dropdown = getElementFactory().getTextBox(By.xpath("//*[@class='dropdown__header']"), "Dropdown");
    private final IButton nextBtn = getElementFactory().getButton(By.xpath("//a[text()='Next']"), "Next");
    private final ICheckBox checkBox = getElementFactory().getCheckBox(CHECKBOX, "Checkbox accept-terms-conditions");
    private final ILabel dropdownField = getElementFactory().getLabel(By.xpath("//*[@class='dropdown__field']"), "Dropdown field");

    private final HelpForm helpForm = new HelpForm();
    private final CookiesForm cookiesForm = new CookiesForm();
    private final TimerForm timerForm = new TimerForm();

    public MainForm() {
        super(By.xpath("//*[@class='login-form']"), "Главная страница - форма регистрации");
    }

    public HelpForm getHelpForm() {
        return helpForm;
    }

    public CookiesForm getCookiesForm() {
        return cookiesForm;
    }

    public TimerForm getTimerForm() {
        return timerForm;
    }

    public void enterEmail(String email) {
        emailInput.clearAndType(email);
    }

    public String getEnterEmail() {
        return emailInput.getAttribute(Attributes.VALUE.toString());
    }

    public void enterDomain(String domain) {
        domainInput.clearAndType(domain);
    }

    public String getEnterDomain() {
        return domainInput.getAttribute(Attributes.VALUE.toString());
    }

    public void enterPassword(String password) {
        passwordInput.clearAndType(password);
    }

    public String getEnterPassword() {
        return passwordInput.getAttribute(Attributes.VALUE.toString());
    }

    public void clickDropdownDomain() {
        dropdown.getJsActions().scrollIntoView();
        dropdown.click();
    }

    public void clickNext() {
        nextBtn.click();
    }

    private List<ILabel> getCorrectDomains() {
        getLocalizedLogger().info("Получаю список верных доменов");
        List<ILabel> allDomains = getElementFactory().findElements(DROPDOWN_ITEM, ILabel.class, ElementState.EXISTS_IN_ANY_STATE);
        return allDomains.subList(1, allDomains.size());
    }

    public void selectRandomDomain() {
        getLocalizedLogger().info("Выбираю случайный домен");
        List<ILabel> domains = getCorrectDomains();
        ILabel domain = domains.get(RandomUtil.randomIndex(domains.size()));
        String domainText = domain.getAttribute(Attributes.TEXT_CONTENT.toString()).trim();
        By itemLocator = By.xpath(String.format("//*[@class='dropdown__list-item' and text()='%s']", domainText));
        getElementFactory().getLabel(itemLocator, domainText).click();
    }

    public void acceptTerms() {
        getLocalizedLogger().info("Чтобы согласиться, убираю галочку, если была.");
        if (!checkBox.isChecked()) {
            checkBox.click();
        }
    }

    public boolean isTermsAccepted() {
        return !getElementFactory().getCheckBox(CHECKBOX, "Checkbox accept-terms-conditions",
                ElementState.EXISTS_IN_ANY_STATE).isChecked();
    }
}
