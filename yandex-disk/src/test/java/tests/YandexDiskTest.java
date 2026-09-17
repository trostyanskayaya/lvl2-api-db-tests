package tests;

import api.DiskApi;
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
        DiskMainPage diskMainPage = new DiskMainPage();
        Assert.assertTrue(diskMainPage.state().waitForDisplayed(),
                String.format("%s is not opened", diskMainPage.getName()));
        diskMainPage.clickLogin();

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

        ApiResponse<UploadLinkResponse> uploadLinkResponse = DiskApi.getUploadLink(String.format("/%s", fileName), false);
        Assert.assertEquals(uploadLinkResponse.getStatusCode(), HttpStatus.SC_OK, "Get upload link status code is not 200");

        ApiResponse<String> uploadResponse = DiskApi.uploadFile(
                uploadLinkResponse.getBody().getHref(),
                fileContent.getBytes(),
                ContentType.TEXT);
        Assert.assertEquals(uploadResponse.getStatusCode(), HttpStatus.SC_CREATED, "File upload status code is not 201");
    }
}
