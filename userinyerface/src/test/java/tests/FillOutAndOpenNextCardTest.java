package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import models.UserData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AvatarAndInterestsForm;
import pages.HomePage;
import pages.MainForm;
import pages.PersonalDetailsForm;

import java.util.List;

public class FillOutAndOpenNextCardTest extends TestBase {
    @Test
    public void transitionsViaCardsTest() {
        AqualityServices.getLogger().info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(),
                String.format("%s не открылась", homePage.getName()));
        AqualityServices.getLogger().info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.state().waitForDisplayed(),
                String.format("%s не открылась", mainForm.getName()));
        AqualityServices.getLogger().info("3. Заполняю форму и нажимаю Next.");
        UserData userData = UserData.generate();
        mainForm.enterPassword(userData.getPassword());
        mainForm.enterEmail(userData.getEmail());
        mainForm.enterDomain(userData.getDomain());
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(mainForm.getEnterPassword(), userData.getPassword(), "Пароль введён неверно");
        softAssert.assertEquals(mainForm.getEnterEmail(), userData.getEmail(), "Email введён неверно");
        softAssert.assertEquals(mainForm.getEnterDomain(), userData.getDomain(), "Домен введён неверно");
        softAssert.assertAll();

        mainForm.clickDropdownDomain();
        mainForm.selectRandomDomain();
        mainForm.acceptTerms();
        Assert.assertTrue(mainForm.isTermsAccepted(), "Условия не приняты");
        mainForm.clickNext();
        AqualityServices.getBrowser().waitForPageToLoad();
        AvatarAndInterestsForm avatarAndInterestsForm = new AvatarAndInterestsForm();
        Assert.assertTrue(avatarAndInterestsForm.state().waitForDisplayed(),
                String.format("%s не открылась", avatarAndInterestsForm.getName()));

        AqualityServices.getLogger().info(" 4. Выбираю 2 случайных интереса");
        avatarAndInterestsForm.unselectAllInterests();
        avatarAndInterestsForm.selectInterestsRandom();
        List<String> selected = avatarAndInterestsForm.getSelectedInterests();

        softAssert = new SoftAssert();
        softAssert.assertEquals(selected.size(), avatarAndInterestsForm.getInterestsCount(), "Выбрано неверное количество интересов");
        for (String interest : selected) {
            softAssert.assertTrue(avatarAndInterestsForm.isInterestsCorrect(interest),
                    String.format("%s не отмечен", interest));
        }
        softAssert.assertAll();

        AqualityServices.getLogger().info(" 5. загружаю изображение");
        avatarAndInterestsForm.uploadAvatar();
        Assert.assertTrue(avatarAndInterestsForm.isAvatarUploaded(), "Изображение не загрузилось");
        AqualityServices.getLogger().info(" 6. нажимаю кнопку 'Next'");
        avatarAndInterestsForm.clickNext();
        AqualityServices.getBrowser().waitForPageToLoad();
        PersonalDetailsForm personalDetailsForm = new PersonalDetailsForm();
        Assert.assertTrue(personalDetailsForm.state().waitForDisplayed(),
                String.format("%s не открылась", personalDetailsForm.getName()));
    }
}
