package pages;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;

public class DocumentPage extends Form {
    private final ILabel shadow = getElementFactory().getLabel(By.cssSelector(".__page-1"), "Document");

    public DocumentPage() {
        super(By.className("js-doc-page"), "Document Page");
    }

    public String getContent() {
        shadow.state().waitForDisplayed();
        SearchContext shadowRoot = shadow.getElement().getShadowRoot();
        return shadowRoot.findElement(By.cssSelector("p")).getText();
    }
}
