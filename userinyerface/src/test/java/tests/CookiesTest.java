package tests;

import base.TestBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;

public class CookiesTest extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(CookiesTest.class);
    @Test
    public void acceptCookies() {
        log.info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isPageLoaded(), homePage.getPageName() + " не открылась");

        log.info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.isPageLoaded(), mainForm.getPageName() + " не открылась");

        log.info("3. Принимаю cookies");
        Assert.assertTrue(mainForm.getCookiesForm().isPageLoaded(), mainForm.getCookiesForm().getPageName() + " не открылась");
        mainForm.getCookiesForm().accept();
        Assert.assertTrue(mainForm.getCookiesForm().isClosed(), mainForm.getCookiesForm().getPageName() + " не закрылась");
    }
}
