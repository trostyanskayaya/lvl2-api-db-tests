package tests;

import api.DiskApi;
import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import dto.ResourceResponse;
import dto.UploadLinkResponse;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.*;
import utils.enums.ContentTypes;
import utils.enums.Expansion;
import utils.enums.ResourceDir;
import utils.readers.ConfigReader;
import utils.readers.TestDataReader;

import java.util.List;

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

        PushCodePage pushCodePage = new PushCodePage();
        if (pushCodePage.state().waitForDisplayed()) {
            pushCodePage.clickLoginWithPassword();
        }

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

        String fileName = RandomUtil.generateFileName(Expansion.TXT.getExeption());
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
        String newFileName = fileName.replace(Expansion.TXT.getExeption(), Expansion.JPG.getExeption());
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
                TestDataReader.getTestData().getTestImageName(), Expansion.JPG.getExeption()));
        ApiResponse<UploadLinkResponse> imageUploadLinkResponse =
                DiskApi.getUploadLink(String.format("/%s", newFileName), true);
        Assert.assertEquals(imageUploadLinkResponse.getStatusCode(),
                HttpStatus.SC_OK, String.format("Get upload link status code is not %d", HttpStatus.SC_OK));

        ApiResponse<String> imageUploadResponse = DiskApi.uploadFile(imageUploadLinkResponse.getBody().getHref(),
                image, ContentTypes.IMAGE_JPEG.getValue());
        Assert.assertEquals(imageUploadResponse.getStatusCode(), HttpStatus.SC_CREATED,
                String.format("Image upload status code is not %d", HttpStatus.SC_CREATED));

        AqualityServices.getLogger().info("9. Open image and verify it matches uploaded");
        AqualityServices.getBrowser().refresh();
        diskPage.openFile(newFileName);
        ImagePage imagePage = new ImagePage();
        softAssert = new SoftAssert();
        softAssert.assertTrue(imagePage.state().waitForDisplayed(),
                String.format("%s is not opened", imagePage.getName()));
        softAssert.assertTrue(imagePage.getImageSrc().contains(newFileName),
                String.format("Image src does not contain file name %s", newFileName));
        softAssert.assertAll();
        imagePage.clickCloseButton();
        Assert.assertTrue(imagePage.state().waitForNotDisplayed(), String.format("%S is not closed", imagePage.getName()));

        AqualityServices.getLogger().info("10. Drag image to trash");
        diskPage.dragFileToTrash(newFileName);
        Assert.assertTrue(diskPage.isFileAbsent(newFileName),
                String.format("File %s is still present on disk after drag to trash", newFileName));

        AqualityServices.getLogger().info("11. Check file is in trash via API");
        AqualityServices.getConditionalWait().waitFor(() -> {
            ApiResponse<ResourceResponse> response = DiskApi.getTrashResources();
            if (response.getStatusCode() != HttpStatus.SC_OK) return false;
            List<ResourceResponse> items = response.getBody().getEmbedded().getItems();
            return items != null && items.stream().anyMatch(item -> newFileName.equals(item.getName()));
        }, "File appears in trash");
        ApiResponse<ResourceResponse> trashListResponse = DiskApi.getTrashResources();
        Assert.assertEquals(trashListResponse.getStatusCode(), HttpStatus.SC_OK,
                "Failed to get trash resources");

        String trashPath = trashListResponse.getBody().getEmbedded().getItems().stream()
                .filter(item -> newFileName.equals(item.getName()))
                .map(ResourceResponse::getPath)
                .findFirst()
                .orElseThrow(() -> new AssertionError(String.format("File %s not found in trash", newFileName)));

        AqualityServices.getLogger().info(String.format("File %s found in trash at path: %s", newFileName, trashPath));

        AqualityServices.getLogger().info("12. Restore file from trash via API");
        ApiResponse<String> restoreResponse = DiskApi.restoreFromTrash(trashPath);
        Assert.assertTrue(
                restoreResponse.getStatusCode() == HttpStatus.SC_CREATED ||
                        restoreResponse.getStatusCode() == HttpStatus.SC_ACCEPTED,
                String.format("Restore status code is not %d or %d", HttpStatus.SC_CREATED, HttpStatus.SC_ACCEPTED));

        AqualityServices.getLogger().info("13. Without refreshing the page, make sure that the file is present on disk again");
        Assert.assertTrue(diskPage.isFilePresent(newFileName),
                String.format("File %s is not present on disk after restore", newFileName));

        AqualityServices.getLogger().info("14. Permanently delete image from trash via API");
        ApiResponse<String> deleteResponse = DiskApi.deletePermanently(newFileName);
        Assert.assertEquals(deleteResponse.getStatusCode(), HttpStatus.SC_NO_CONTENT,
                String.format("Delete status code is not %d", HttpStatus.SC_NO_CONTENT));

        AqualityServices.getLogger().info("15. Without refreshing the page, make sure that the image is not on the disk.");
        diskPage.clickTrash();
        diskPage.clickFiles();
        diskPage.refreshFilesListSorted();

        Assert.assertTrue(diskPage.isFileAbsent(newFileName),
                String.format("File %s is present on disk after delete", newFileName));
    }
}
