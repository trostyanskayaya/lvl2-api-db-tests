package tests;

import base.TestBase;
import models.UserData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;

public class FillOutAndOpenNextCard extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(FillOutAndOpenNextCard.class);

    @Test
    public void testForm() {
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
        mainForm.clickDropdownDomain();
        mainForm.selectDomain(UserData.randomDomain());
        mainForm.acceptTerms();
        mainForm.clickNext();
    }
}
