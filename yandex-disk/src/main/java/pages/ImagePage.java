package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.enums.Attribute;

public class ImagePage extends Form {
    private final ILabel image = getElementFactory().getLabel(
            By.className("scalable-preview__image"), "Preview image");
    private final IButton closeBtn = getElementFactory().getButton(
            By.xpath("//button[contains(@class,'slider__button_close')]"), "Close");

    public ImagePage() {
        super(By.className("scalable-preview__image"), "Image Page");
    }

    public String getImageSrc() {
        return image.getAttribute(Attribute.SRC.getValue());
    }

    public void clickCloseButton() {
        closeBtn.click();
    }
}
