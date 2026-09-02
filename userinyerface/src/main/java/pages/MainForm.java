package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RandomUtil;
import utils.readers.TestDataReader;

import java.util.ArrayList;
import java.util.List;

public class MainForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='login-form']");
    private static final By EMAIL_INPUT = By.xpath("//input[@placeholder='Your email']");
    private static final By DOMAIN_INPUT = By.xpath("//input[@placeholder='Domain']");
    private static final By PASSWORD_INPUT = By.xpath("//input[@placeholder='Choose Password']");
    private static final By DROPDOWN_ITEM = By.xpath("//*[@class='dropdown__list-item']");
    private static final By DROPDOWN_DOMAIN = By.xpath("//*[@class='dropdown__header']");
    private static final By NEXT_BUTTON = By.xpath("//a[text()='Next']");
    private static final By CHECKBOX = By.xpath("//label[@for='accept-terms-conditions']");
    private static final By DROPDOWN_FIELD = By.xpath("//*[@class='dropdown__field']");

    private static final Logger log = LoggerFactory.getLogger(MainForm.class);

    private final ITextBox domainInput = AqualityServices.getElementFactory().getTextBox(DOMAIN_INPUT, "Domain");
    private final ITextBox emailInput = AqualityServices.getElementFactory().getTextBox(EMAIL_INPUT, "Email");
    private final ITextBox passwordInput = AqualityServices.getElementFactory().getTextBox(PASSWORD_INPUT, "Password");
    private final ITextBox dropdown = AqualityServices.getElementFactory().getTextBox(DROPDOWN_DOMAIN, "Dropdown");
    private final IButton nextBtn = AqualityServices.getElementFactory().getButton(NEXT_BUTTON, "Next Button");
    private final ICheckBox checkBox = AqualityServices.getElementFactory().getCheckBox(CHECKBOX, "Checkbox accept-terms-conditions");
    private final ILabel dropdownField = AqualityServices.getElementFactory().getLabel(DROPDOWN_FIELD, "Dropdown field");

    private final HelpForm helpForm = new HelpForm();
    private final CookiesForm cookiesForm = new CookiesForm();
    private final TimerForm timerForm = new TimerForm();

    public MainForm() {
        super(PAGE_LOCATOR, "Главная страница - форма регистрации");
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
        log.info("Получаю список верных доменов");
        List<ILabel> allDomains = AqualityServices.getElementFactory().findElements(DROPDOWN_ITEM, ILabel.class, ElementState.EXISTS_IN_ANY_STATE);
        List<ILabel> correctDomains = new ArrayList<>();
        for (ILabel domain : allDomains) {
            if (!TestDataReader.getTrapsDomains().contains(domain.getAttribute(Attributes.TEXT_CONTENT.toString()).trim())) {
                correctDomains.add(domain);
            }
        }
        return correctDomains;
    }

    public String selectRandomDomain() {
        log.info("Выбираю случайный домен");
        List<ILabel> domains = getCorrectDomains();
        ILabel domain = domains.get(RandomUtil.randomIndex(domains.size()));
        String domainText = domain.getAttribute(Attributes.TEXT_CONTENT.toString()).trim();
        By itemLocator = By.xpath(String.format("//*[@class='dropdown__list-item' and text()='%s']", domainText));
        AqualityServices.getElementFactory().getLabel(itemLocator, domainText).click();
        return domainText;
    }

    public String getSelectedDomain() {
        return dropdownField.getText().trim();
    }

    public void acceptTerms() {
        log.info("Чтобы согласиться, убираю галочку, если была.");
        if (!checkBox.isChecked()) {
            checkBox.click();
        }
    }

    public boolean isTermsAccepted() {
        return !AqualityServices.getElementFactory().getCheckBox(CHECKBOX, "Checkbox accept-terms-conditions",
                ElementState.EXISTS_IN_ANY_STATE).isChecked();
    }
}
