package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import models.UserData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AvatarAndInterestsForm;
import pages.HomePage;
import pages.MainForm;
import pages.PersonalDetailsForm;

import java.util.List;

public class FillOutAndOpenNextCardTest extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(FillOutAndOpenNextCardTest.class);

    @Test
    public void transitionsViaCardsTest() {
        log.info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isPageLoaded(), homePage.getPageName() + " не открылась");

        log.info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.isPageLoaded(), mainForm.getPageName() + " не открылась");

        log.info("3. Заполняю форму и нажимаю Next.");
        UserData userData = UserData.generate();
        mainForm.enterPassword(userData.getPassword());
        mainForm.enterEmail(userData.getEmail());
        mainForm.enterDomain(userData.getDomain());
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertEquals(mainForm.getEnterPassword(), userData.getPassword(), "Пароль введён неверно");
        softAssert1.assertEquals(mainForm.getEnterEmail(), userData.getEmail(), "Email введён неверно");
        softAssert1.assertEquals(mainForm.getEnterDomain(), userData.getDomain(), "Домен введён неверно");
        softAssert1.assertAll();

        mainForm.clickDropdownDomain();
        String selectedDomain = mainForm.selectRandomDomain();
        Assert.assertEquals(mainForm.getSelectedDomain(), selectedDomain, "Выбран неверный домен");
        mainForm.acceptTerms();
        Assert.assertTrue(mainForm.isTermsAccepted(), "Условия не приняты");
        mainForm.clickNext();
        AqualityServices.getBrowser().waitForPageToLoad();
        AvatarAndInterestsForm avatarAndInterestsForm = new AvatarAndInterestsForm();
        Assert.assertTrue(avatarAndInterestsForm.isPageLoaded(), avatarAndInterestsForm.getPageName() + " не открылась");

        log.info(" 4. Выбираю 2 случайных интереса");
        avatarAndInterestsForm.unselectAllInterests();
        List<String> selected = avatarAndInterestsForm.selectInterestsRandom();
        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertEquals(selected.size(), avatarAndInterestsForm.getInterestsCount(), "Выбрано неверное количество интересов");
        for (String interest : selected) {
            softAssert2.assertTrue(avatarAndInterestsForm.isInterestsCorrect(interest), interest + " не отмечен");
        }
        softAssert2.assertAll();

        log.info(" 5. загружаю изображение");
        avatarAndInterestsForm.uploadAvatar();
        Assert.assertTrue(avatarAndInterestsForm.isAvatarUploaded(), "Изображение не загрузилось");
        log.info(" 6. нажимаю кнопку 'Next'");
        avatarAndInterestsForm.clickNext();
        AqualityServices.getBrowser().waitForPageToLoad();
        PersonalDetailsForm personalDetailsForm = new PersonalDetailsForm();
        Assert.assertTrue(personalDetailsForm.isPageLoaded(), personalDetailsForm.getPageName() + " не открылась");
    }
}
