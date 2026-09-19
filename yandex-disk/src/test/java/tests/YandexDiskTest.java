package tests;

import api.DiskApi;
import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import dto.UploadLinkResponse;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.*;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

public class YandexDiskTest extends TestBase {
    private SoftAssert softAssert;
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
        Assert.assertEquals(uploadLinkResponse.getStatusCode(), HttpStatus.SC_OK, String.format("Get upload link status code is not %d", HttpStatus.SC_OK));

        ApiResponse<String> uploadResponse = DiskApi.uploadFile(
                uploadLinkResponse.getBody().getHref(),
                fileContent.getBytes(),
                ContentType.TEXT.toString());
        Assert.assertEquals(uploadResponse.getStatusCode(), HttpStatus.SC_CREATED, String.format("File upload status code is not %d", HttpStatus.SC_CREATED));

        AqualityServices.getLogger().info("4. Check file appeared on disk without page refresh");
        Assert.assertTrue(diskPage.isFilePresent(fileName),
                String.format("File %s is not present on disk", fileName));

        AqualityServices.getLogger().info("Open the document in a new tab.");
        String mainTab = AqualityServices.getBrowser().tabs().getCurrentTabHandle();
        diskPage.openFile(fileName);
        AqualityServices.getBrowser().tabs().switchToLastTab();
        AqualityServices.getLogger().info("5. Make sure that the document’s contents match those in the sent file.");
        DocumentPage documentPage = new DocumentPage();
        String contentDocument = documentPage.getContent();
        Assert.assertEquals(contentDocument, fileContent, "The content in the document does not match the sent file");
        AqualityServices.getLogger().info("close the tab");
        AqualityServices.getBrowser().tabs().closeTab();
        AqualityServices.getBrowser().tabs().switchToTab(mainTab);

        AqualityServices.getLogger().info("6. Change file extension to jpg via API");
        String newFileName = fileName.replace(TestDataReader.getTestData().getTxtExtension(),
                TestDataReader.getTestData().getJpgExtension());
        ApiResponse<String> moveResponse = DiskApi.moveResponse(String.format("%s", fileName),
                String.format("%s", newFileName));
        Assert.assertEquals(moveResponse.getStatusCode(), HttpStatus.SC_CREATED,
                String.format("Move resource status code is not %d", HttpStatus.SC_CREATED));

        AqualityServices.getLogger().info("7. Without refreshing the page, make sure that the file extension has changed.");
        softAssert = new SoftAssert();
        softAssert.assertTrue(diskPage.isFileAbsent(fileName),
                String.format("File %s is present on disk", fileName));
        softAssert.assertTrue(diskPage.isFilePresent(newFileName),
                String.format("File %s is not present on disk", newFileName));
        softAssert.assertAll();

        AqualityServices.getLogger().info("8. Upload image with the same name via API");
        byte[] image = FileUtil.readFileAsBytes(String.format("%s%s%s", ResourceDir.IMAGES.getPath(),
                TestDataReader.getTestData().getTestImageName(), TestDataReader.getTestData().getJpgExtension()));
        ApiResponse<UploadLinkResponse> imageUploadLinkResponse =
                DiskApi.getUploadLink(String.format("/%s", newFileName), true);
        Assert.assertEquals(imageUploadLinkResponse.getStatusCode(),
                HttpStatus.SC_OK, String.format("Get upload link status code is not %d", HttpStatus.SC_OK));

        ApiResponse<String> imageUploadResponse = DiskApi.uploadFile(imageUploadLinkResponse.getBody().getHref(),
                image, ContentTypes.IMAGE_JPEG.getValue());
        Assert.assertEquals(imageUploadResponse.getStatusCode(), HttpStatus.SC_CREATED,
                String.format("Image upload status code is not %d", HttpStatus.SC_CREATED));

        AqualityServices.getLogger().info("9. Open image and verify it matches uploaded");
        diskPage.openFile(newFileName);
        ImagePage imagePage = new ImagePage();
        softAssert = new SoftAssert();
        softAssert.assertTrue(imagePage.state().waitForDisplayed(),
                String.format("%s is not opened", imagePage.getName()));
        softAssert.assertTrue(imagePage.getImageSrc().contains(newFileName),
                String.format("Image src does not contain file name %s", newFileName));
        softAssert.assertAll();
        imagePage.close();
        Assert.assertTrue(imagePage.state().waitForNotDisplayed(), String.format("%S is not closed", imagePage.getName()));


    }
}
