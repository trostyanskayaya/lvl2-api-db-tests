package tests;

import base.TestBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;

public class HideHelpFormTest extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(HideHelpFormTest.class);

    @Test
    public void hideHelpFormTest() {
        log.info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isPageLoaded(), homePage.getPageName() + " не открылась");

        log.info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.isPageLoaded(), mainForm.getPageName() + " не открылась");

        log.info("3. Скрываю форму помощи.");
        Assert.assertTrue(mainForm.getHelpForm().isPageLoaded(), mainForm.getHelpForm().getPageName() + " не загрузилась");
        mainForm.getHelpForm().hideHelpForm();
        Assert.assertTrue(mainForm.getHelpForm().isHidden(), mainForm.getHelpForm().getPageName() + " не скрыта");
    }
}
