package pages;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import dto.TestInfo;
import org.openqa.selenium.By;
import utils.enums.Attributes;
import utils.enums.TestInfoHeader;

public class TestInfoPage extends Form {
    private static final String IMAGE_PNG_BASE64_PREFIX = "data:image/png;base64,";

    public TestInfoPage(String testName) {
        super(By.xpath(
                String.format("//p[@class='list-group-item-text' and text()='%s']", testName)),
                "Test Info Page");
    }

    private String getFieldValue(TestInfoHeader header) {
        return getElementFactory().getLabel(
                By.xpath(String.format(
                        "//*[text()='%s']/following-sibling::p", header.getValue())),
                header.getValue()).getText();
    }

    private String stripLabel(String text, String label) {
        return text.replace(String.format( "%s:", label), "").trim();
    }

    private String getTimeFieldValue(TestInfoHeader header) {
        String text = getElementFactory().getLabel(
                By.xpath(String.format(
                        "//p[contains(text(),'%s')]", header.getValue())),
                header.getValue()).getText();
        return stripLabel(text, header.getValue());
    }

    public String getStatus() {
        return getElementFactory().getLabel(
                By.xpath(String.format("//*[text()='%s']/following-sibling::p//span",
                        TestInfoHeader.STATUS.getValue())),
                TestInfoHeader.STATUS.getValue()).getText();
    }

    private ILabel getAttachmentImage() {
        return getElementFactory().getLabel(
                By.xpath(String.format("//table[.//th[text()='%s']]//img",
                        TestInfoHeader.ATTACHMENT.getValue())),
                "Screenshot");
    }

    public String getAttachmentBase64() {
        return getAttachmentImage()
                .getAttribute(Attributes.SRC.getValue())
                .replace(IMAGE_PNG_BASE64_PREFIX, "");
    }

    public String getProjectName() {
        return getFieldValue(TestInfoHeader.PROJECT_NAME);
    }

    public String getEnvironment() {
        return getFieldValue(TestInfoHeader.ENVIRONMENT);
    }

    public TestInfo getTestInfo() {
        return new TestInfo(
                getFieldValue(TestInfoHeader.TEST_NAME),
                getFieldValue(TestInfoHeader.TEST_METHOD_NAME),
                getStatus(),
                getTimeFieldValue(TestInfoHeader.START_TIME),
                getTimeFieldValue(TestInfoHeader.END_TIME),
                getTimeFieldValue(TestInfoHeader.DURATION)
        );
    }
}
