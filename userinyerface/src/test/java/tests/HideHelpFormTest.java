package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;

public class HideHelpFormTest extends TestBase {
    @Test
    public void hideHelpFormTest() {
        AqualityServices.getLogger().info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(),
                String.format("%s не открылась", homePage.getName()));

        AqualityServices.getLogger().info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.state().waitForDisplayed(),
                String.format("%s не открылась", mainForm.getName()));

        Assert.assertTrue(mainForm.getHelpForm().state().waitForDisplayed(),
                String.format("%s не загрузилась", mainForm.getHelpForm().getName()));
        AqualityServices.getLogger().info("3. Скрываю форму помощи.");
        mainForm.getHelpForm().hideHelpForm();
        Assert.assertTrue(mainForm.getHelpForm().isHidden(),
                String.format("%s не скрыта", mainForm.getHelpForm().getName()));
    }
}
