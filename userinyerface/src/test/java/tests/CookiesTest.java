package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;

public class CookiesTest extends TestBase {
    @Test
    public void acceptCookies() {
        AqualityServices.getLogger().info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(), String.format("%s не открылась", homePage.getName()));

        AqualityServices.getLogger().info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.state().waitForDisplayed(), String.format("%s не открылась", mainForm.getName()));

        AqualityServices.getLogger().info("3. Принимаю cookies");
        Assert.assertTrue(mainForm.getCookiesForm().state().waitForDisplayed(), String.format("%s не открылась", mainForm.getCookiesForm().getName()));        mainForm.getCookiesForm().accept();
        Assert.assertTrue(mainForm.getCookiesForm().state().waitForNotDisplayed(), String.format("%s не закрылась", mainForm.getCookiesForm().getName()));    }
}
