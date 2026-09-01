package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TimerForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[contains(@class,'timer')]");
    private final ILabel timer = AqualityServices.getElementFactory().getLabel(PAGE_LOCATOR, "timer");

    public TimerForm() {
        super(PAGE_LOCATOR, "Timer Form");
    }

    public LocalTime getTimerValue() {
        return LocalTime.parse(timer.getText().trim(), DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
