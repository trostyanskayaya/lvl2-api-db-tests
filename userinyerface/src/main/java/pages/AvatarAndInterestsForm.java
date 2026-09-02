package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RandomUtil;
import utils.StringUtil;
import utils.readers.TestDataReader;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AvatarAndInterestsForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='avatar-and-interests__form']");
    private static final By INTERESTS = By.xpath("//label[@class='checkbox__label']");
    private static final By NEXT_BUTTON = By.xpath("//button[text()='Next']");
    private static final Logger log = LoggerFactory.getLogger(AvatarAndInterestsForm.class);
    private final IButton nextBtn = AqualityServices.getElementFactory().getButton(NEXT_BUTTON, "Next");
    private static final By UNSELECT_ALL = By.xpath("//label[@for='interest_unselectall']");
    private final IButton unselectAll = AqualityServices.getElementFactory().getButton(UNSELECT_ALL, "Unselect all");
    private static final By UPLOAD_BUTTON = By.xpath("//a[@class='avatar-and-interests__upload-button']");
    private final IButton uploadBtn = AqualityServices.getElementFactory().getButton(UPLOAD_BUTTON, "Upload Button");
    private static final By AVATAR_IMAGE = By.xpath("//*[@class='avatar-and-interests__avatar-image']");
    private static final By INTERESTS_TITLE = By.xpath("//*[contains(@class,'avatar-and-interests__interests-section')]//*[@class='avatar-and-interests__title']");
    private final ILabel interestsTitle = AqualityServices.getElementFactory().getLabel(INTERESTS_TITLE, "INTERESTS TITLE");

    public AvatarAndInterestsForm() {
        super(PAGE_LOCATOR, "Avatar And Interests Form");
    }

    public void unselectAllInterests() {
        unselectAll.click();
    }

    private List<ILabel> getInterests() {
        log.info("Получаю список верных интересов");
        List<ILabel> interests = AqualityServices.getElementFactory().findElements(INTERESTS, ILabel.class);
        List<ILabel> correctInterests = new ArrayList<>();
        for (ILabel interest : interests) {
            if (!TestDataReader.getTrapsInterests().contains(interest.getAttribute("for"))) {
                correctInterests.add(interest);
            }
        }
        return correctInterests;
    }

    public List<String> selectInterestsRandom() {
        log.info("Выбираю случайные интересы");
        List<ILabel> interests = getInterests();
        List<String> selected = new ArrayList<>();
        while (selected.size() < getInterestsCount()) {
            int index = RandomUtil.randomIndex(interests.size());
            String interestName = interests.get(index).getAttribute("for");
            if (!selected.contains(interestName)) {
                selected.add(interestName);
                interests.get(index).click();
            }
        }
        return selected;
    }

    public boolean isInterestsCorrect(String interestName) {
        log.info("Проверяю корректность выбранных интересов");
        By checkbox = By.xpath(String.format("//input[@id='%s']", interestName));
        return AqualityServices.getElementFactory().getCheckBox(checkbox, interestName, ElementState.EXISTS_IN_ANY_STATE).isChecked();
    }

    public void clickNext() {
        nextBtn.click();
    }

    public void uploadAvatar() {
        log.info("Загружаю изображение: {}", TestDataReader.getAvatarPath());
        try {
            String imagePath = Path.of(Objects.requireNonNull(
                    getClass().getClassLoader().getResource(TestDataReader.getAvatarPath())).toURI()).toString();

            uploadBtn.click();

            Robot robot = new Robot();

            StringSelection selection = new StringSelection(imagePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            robot.delay(1000);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (URISyntaxException | AWTException e) {
            throw new RuntimeException("Ошибка при загрузке изображения", e);
        }
    }

    public boolean isAvatarUploaded() {
        log.info("Проверяю наличие загруженного аватара на странице");
        ILabel avatarImage = AqualityServices.getElementFactory().getLabel(AVATAR_IMAGE, "Avatar Image",
                ElementState.EXISTS_IN_ANY_STATE);
        avatarImage.state().waitForDisplayed();
        return avatarImage.getAttribute(Attributes.STYLE.toString()).contains("background-image");
    }

    public int getInterestsCount() {
        log.info("Получаю требуемое количество интересов");
        String title = interestsTitle.getText().trim();
        return StringUtil.getInt(title);
    }
}
