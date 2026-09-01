package pages;

import org.openqa.selenium.By;

public class PersonalDetailsForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='personal-details']");

    public PersonalDetailsForm() {
        super(PAGE_LOCATOR, "Personal Details Form");
    }
}
