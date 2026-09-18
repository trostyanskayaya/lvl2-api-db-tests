package tests;

import api.DiskApi;
import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import dto.UploadLinkResponse;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ApiResponse;
import utils.RandomUtil;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

public class YandexDiskTest extends TestBase {
    @Test
    public void yandexDiskTest() {
        AqualityServices.getLogger().info("1. Go to the Yandex Disk website");
        DiskMainPage diskMainPage = new DiskMainPage();
        Assert.assertTrue(diskMainPage.state().waitForDisplayed(),
                String.format("%s is not opened", diskMainPage.getName()));
        diskMainPage.clickLogin();

        AqualityServices.getLogger().info("2. Log in");
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue(loginPage.state().waitForDisplayed(),
                String.format("%s is not opened", loginPage.getName()));
        loginPage.enterLogin(ConfigReader.getLogin());
        loginPage.clickNext();

        PasswordPage passwordPage = new PasswordPage();
        Assert.assertTrue(passwordPage.state().waitForDisplayed(),
                String.format("%s is not opened", passwordPage.getName()));
        passwordPage.enterPassword(ConfigReader.getPassword());
        passwordPage.clickNext();

        WebauthnPage webauthnPage = new WebauthnPage();
        if (webauthnPage.state().waitForDisplayed()) {
            webauthnPage.clickRemindLater();
        }

        DiskPage diskPage = new DiskPage();
        Assert.assertTrue(diskPage.state().waitForDisplayed(),
                String.format("%s is not opened", diskPage.getName()));

        String fileName = RandomUtil.generateFileName(TestDataReader.getTestData().getTxtExtension());
        String fileContent = RandomUtil.generateText();
        AqualityServices.getLogger().info(String.format("3. Upload text file via API. File name: %s, content: %s", fileName, fileContent));

        ApiResponse<UploadLinkResponse> uploadLinkResponse = DiskApi.getUploadLink(String.format("/%s", fileName), false);
        Assert.assertEquals(uploadLinkResponse.getStatusCode(), HttpStatus.SC_OK, "Get upload link status code is not 200");

        ApiResponse<String> uploadResponse = DiskApi.uploadFile(
                uploadLinkResponse.getBody().getHref(),
                fileContent.getBytes(),
                ContentType.TEXT);
        Assert.assertEquals(uploadResponse.getStatusCode(), HttpStatus.SC_CREATED, "File upload status code is not 201");

        AqualityServices.getLogger().info("4. Check file appeared on disk without page refresh");
        Assert.assertTrue(diskPage.isFilePresent(fileName),
                String.format("File %s is not present on disk", fileName));

        String mainTab = AqualityServices.getBrowser().tabs().getCurrentTabHandle();
        diskPage.openFile(fileName);
        AqualityServices.getBrowser().tabs().switchToLastTab();
        DocumentPage documentPage = new DocumentPage();
        String contentDocument = documentPage.getContent();
        Assert.assertEquals(contentDocument, fileContent, "The content in the document does not match the sent file");
        AqualityServices.getBrowser().tabs().closeTab();
        AqualityServices.getBrowser().tabs().switchToTab(mainTab);
    }
}
