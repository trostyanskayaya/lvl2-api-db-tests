package pages;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DiskPage extends Form {
    public DiskPage() {
        super(By.xpath("//a[@data-testid='orb-service-header']"), "Disk Page");
    }
}
