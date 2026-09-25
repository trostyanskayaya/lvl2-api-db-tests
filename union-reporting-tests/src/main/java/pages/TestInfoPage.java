package pages;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.enums.Attributes;
import utils.enums.TestInfoHeader;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TestInfoPage extends Form {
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

    private String getTimeFieldValue(TestInfoHeader header) {
        return getElementFactory().getLabel(
                By.xpath(String.format(
                        "//p[contains(text(),'%s')]", header.getValue())),
                header.getValue()).getText();
    }

    public String getStatus() {
        return getElementFactory().getLabel(
                By.xpath(String.format("//*[text()='%s']/following-sibling::p//span", TestInfoHeader.STATUS.getValue())),
                TestInfoHeader.STATUS.getValue()).getText();
    }

    public String getAttachmentBase64() {
        String src = getElementFactory().getLabel(
                By.xpath(String.format("//table[.//th[text()='%s']]//img", TestInfoHeader.ATTACHMENT.getValue())),
                "Screenshot").getAttribute(Attributes.SRC.getValue());
        return src.replace("data:image/png;base64,", "");
    }

    public String getProjectName() {
        return getFieldValue(TestInfoHeader.PROJECT_NAME);
    }

    public String getTestName() {
        return getFieldValue(TestInfoHeader.TEST_NAME);
    }

    public String getMethodName() {
        return getFieldValue(TestInfoHeader.TEST_METHOD_NAME);
    }

    public String getStartTime() {
        return getTimeFieldValue(TestInfoHeader.START_TIME);
    }

    public LocalDateTime getEndTime() {
        String text = getTimeFieldValue(TestInfoHeader.END_TIME);
        String value = text.replace(TestInfoHeader.END_TIME.getValue() + ":", "").trim();
        return value.isEmpty() ? null : LocalDateTime.parse(value, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.S"));
    }

    public LocalTime getDuration() {
        String text = getTimeFieldValue(TestInfoHeader.DURATION);
        String value = text.replace(TestInfoHeader.DURATION.getValue() + ":", "").trim();
        return value.isEmpty() ? null : LocalTime.parse(value, DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
    }

    public String getEnvironment() {
        return getFieldValue(TestInfoHeader.ENVIRONMENT);
    }
}
