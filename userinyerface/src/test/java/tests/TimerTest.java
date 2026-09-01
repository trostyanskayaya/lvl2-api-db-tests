package tests;

import base.TestBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MainForm;
import utils.readers.TestDataReader;

public class TimerTest extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(TimerTest.class);

    @Test
    public void correctTimerStart() {
        log.info("1. Перехожу на домашнюю страницу.");
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isPageLoaded(), homePage.getPageName() + " не открылась");

        log.info("2. Кликаю по ссылке HERE для перехода на следующую страницу.");
        homePage.clickHereLink();
        MainForm mainForm = new MainForm();
        Assert.assertTrue(mainForm.isPageLoaded(), mainForm.getPageName() + " не открылась");

        log.info("3. Проверяю корректность запуска таймера");
        Assert.assertEquals(mainForm.getTimerForm().getTimerValue(), TestDataReader.getTimerValue(), "Таймер не начинается с " + TestDataReader.getTimerValue());
    }
}
