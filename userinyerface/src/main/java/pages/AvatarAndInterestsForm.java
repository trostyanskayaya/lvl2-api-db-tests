package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.Attributes;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import org.checkerframework.checker.units.qual.N;
import org.openqa.selenium.By;
import utils.RandomUtil;
import utils.readers.TestDataReader;

import java.util.ArrayList;
import java.util.List;

public class AvatarAndInterestsForm extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='avatar-and-interests__form']");
    private static final By INTERESTS = By.xpath("//label[@class='checkbox__label']");
    private static final By NEXT_BUTTON = By.xpath("//button[text()='Next']");
    private final IButton nextBtn = AqualityServices.getElementFactory().getButton(NEXT_BUTTON, "Next");
    private static final By UNSELECT_ALL = By.xpath("//label[@for='interest_unselectall']");
    private final IButton unselectAll = AqualityServices.getElementFactory().getButton(UNSELECT_ALL, "Unselect all");

    public AvatarAndInterestsForm() {
        super(PAGE_LOCATOR, "Avatar And Interests Form");
    }

    public void unselectAllInterests() {
        unselectAll.click();
    }

    private List<ILabel> getInterests() {
        List<ILabel> interests = AqualityServices.getElementFactory().findElements(INTERESTS, ILabel.class);
        List<ILabel> correctInterests = new ArrayList<>();
        for (ILabel interest : interests) {
            if (!TestDataReader.getTrapsInterests().contains(interest.getAttribute("for"))) {
                correctInterests.add(interest);
            }
        }
        return correctInterests;
    }

    public void selectInterestsRandom() {
        List<ILabel> interests = getInterests();
        List<Integer> interestNumbers = new ArrayList<>();
        while (interestNumbers.size() < TestDataReader.getInterestsCount()) {
            int index = RandomUtil.randomIndex(interests.size());
            if (!interestNumbers.contains(index)) {
                interestNumbers.add(index);
                interests.get(index).click();
            }
        }
    }

    public void clickNext() {
        nextBtn.click();
    }
}
