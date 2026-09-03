package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TimerForm extends Form {
    private final By PAGE_LOCATOR = By.xpath("//*[contains(@class,'timer')]");
    private final ILabel timer = getElementFactory().getLabel(PAGE_LOCATOR, "Timer");
    private final DateTimeFormatter TIMER_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public TimerForm() {
        super(By.xpath("//*[contains(@class,'timer')]"), "Timer Form");
    }

    public LocalTime getTimerValue() {
        return LocalTime.parse(timer.getText().trim(), TIMER_FORMAT);
    }
}
