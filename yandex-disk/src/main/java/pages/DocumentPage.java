package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.JsUtil;

public class DocumentPage extends Form {
    private final ILabel shadow = getElementFactory().getLabel(By.cssSelector(".__page-1"), "Document");

    public DocumentPage() {
        super(By.className("js-doc-page"), "Document Page");
    }

    public String getContent() {
        shadow.state().waitForDisplayed();
        AqualityServices.getConditionalWait().waitFor(() ->
                JsUtil.executeScript("getDocumentContent.js") != null);
        return (String) JsUtil.executeScript("getDocumentContent.js");
    }
}
