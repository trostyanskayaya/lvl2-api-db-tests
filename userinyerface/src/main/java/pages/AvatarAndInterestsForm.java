package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import elements.Attribute;
import org.openqa.selenium.By;
import utils.FileUtil;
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

public class AvatarAndInterestsForm extends Form {
    private final By INTERESTS = By.xpath("//label[@class='checkbox__label' " +
            "and not(@for='interest_selectall') " +
            "and not(@for='interest_unselectall')]");
    private final IButton nextBtn = getElementFactory().
            getButton(By.xpath("//button[text()='Next']"), "Next");
    private final IButton unselectAll = getElementFactory().
            getButton(By.xpath("//label[@for='interest_unselectall']"), "Unselect all");
    private final IButton uploadBtn = getElementFactory().
            getButton(By.xpath("//a[@class='avatar-and-interests__upload-button']"), "Upload");
    private final By AVATAR_IMAGE = By.xpath("//*[@class='avatar-and-interests__avatar-image']");
    private final ILabel interestsTitle = getElementFactory().
            getLabel(By.xpath("//*[contains(@class,'avatar-and-interests__interests-section')]" +
                    "//*[@class='avatar-and-interests__title']"),
                    "INTERESTS TITLE");

    public AvatarAndInterestsForm() {
        super(By.xpath("//*[@class='avatar-and-interests__form']"), "Avatar And Interests Form");
    }

    public void unselectAllInterests() {
        unselectAll.click();
    }

    private List<ILabel> getInterests() {
        return getElementFactory().findElements(INTERESTS, ILabel.class);
    }

    public void selectInterestsRandom() {
        getLocalizedLogger().info("Выбираю случайные интересы");
        List<ILabel> interests = getInterests();
        List<String> selected = new ArrayList<>();
        while (selected.size() < TestDataReader.getInterestsCount()) {
            int index = RandomUtil.randomIndex(interests.size());
            String interestName = interests.get(index).getAttribute(Attribute.FOR.toString());
            if (!selected.contains(interestName)) {
                selected.add(interestName);
                interests.get(index).click();
            }
        }
    }

    public List<String> getSelectedInterests() {
        List<ILabel> interests = getInterests();
        List<String> selected = new ArrayList<>();
        for (ILabel interest : interests) {
            if (isInterestsCorrect(interest.getAttribute(Attribute.FOR.toString()))) {
                selected.add(interest.getAttribute(Attribute.FOR.toString()));
            }
        }
        return selected;
    }

    public boolean isInterestsCorrect(String interestName) {
        getLocalizedLogger().info("Проверяю корректность выбранных интересов");
        By checkbox = By.xpath(String.format("//input[@id='%s']", interestName));
        return getElementFactory().getCheckBox(checkbox, interestName, ElementState.EXISTS_IN_ANY_STATE).isChecked();
    }

    public void clickNext() {
        nextBtn.click();
    }

    public void uploadAvatar() {
        getLocalizedLogger().info("Загружаю изображение: {}", TestDataReader.getAvatarPath());
        uploadBtn.click();
        FileUtil.uploadAvatar(TestDataReader.getAvatarPath());
    }

    public boolean isAvatarUploaded() {
        getLocalizedLogger().info("Проверяю наличие загруженного аватара на странице");
        ILabel avatarImage = getElementFactory().getLabel(AVATAR_IMAGE, "Avatar Image",
                ElementState.EXISTS_IN_ANY_STATE);
        avatarImage.state().waitForDisplayed();
        return avatarImage.getAttribute(Attributes.STYLE.toString()).contains("background-image");
    }

    public int getInterestsCount() {
        getLocalizedLogger().info("Получаю требуемое количество интересов");
        String title = interestsTitle.getText().trim();
        return StringUtil.getInt(title);
    }
}
