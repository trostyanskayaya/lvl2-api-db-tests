package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;
import utils.readers.TestDataReader;

public class TimerTest extends TestBase {
    @Test
    public void correctTimerStart() {
        AqualityServices.getLogger().info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(),
                String.format("%s не открылась", homePage.getName()));

        AqualityServices.getLogger().info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.state().waitForDisplayed(),
                String.format("%s не открылась", mainForm.getName()));

        AqualityServices.getLogger().info("3. Проверяю корректность запуска таймера");
        Assert.assertEquals(mainForm.getTimerForm().getTimerValue(), TestDataReader.getTimerValue(),
                String.format("Таймер не начинается с %s", TestDataReader.getTimerValue()));
    }
}
