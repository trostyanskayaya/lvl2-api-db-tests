package tests;

import aquality.selenium.browser.AqualityServices;
import base.TestBase;
import io.restassured.response.Response;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.ApiUtil;
import utils.Endpoints;
import utils.Specifications;
import utils.readers.TestDataReader;

import java.util.Arrays;
import java.util.List;

public class UserTest extends TestBase {
    private SoftAssert softAssert;
    private User expectedUser;

    @Test (priority = 1)
    public void getAllUsersTest() {
        AqualityServices.getLogger().info("5. Send a GET request to retrieve all users (/users).");
        Response response = ApiUtil.get(Endpoints.USERS.getPath());
        response.then().spec(Specifications.responseSpec(200));

        Assert.assertTrue(response.contentType().contains("application/json"), "Response is not JSON");
        List<User> users = Arrays.asList(response.as(User[].class));
        Assert.assertFalse(users.isEmpty(), "The list of users is empty");

        AqualityServices.getLogger().info(String.format("get the expected user c id=%s", TestDataReader.getExpectedUserId()));
        for (User user : users) {
            if (user.getId() == TestDataReader.getExpectedUserId()) {
                expectedUser = user;
                break;
            }
        }
        Assert.assertNotNull(expectedUser, String.format("User with id=%s not found", TestDataReader.getExpectedUserId()));

        AqualityServices.getLogger().info("verify the expected user data");
        softAssert = new SoftAssert();
        softAssert.assertEquals(expectedUser.getName(), TestDataReader.getExpectedUserName(), "name does not match");
        softAssert.assertEquals(expectedUser.getUsername(), TestDataReader.getExpectedUserUsername(), "username does not match");
        softAssert.assertEquals(expectedUser.getEmail(), TestDataReader.getExpectedUserEmail(), "email does not match");
        softAssert.assertEquals(expectedUser.getAddress().getStreet(), TestDataReader.getExpectedUserStreet(), "street does not match");
        softAssert.assertEquals(expectedUser.getAddress().getSuite(), TestDataReader.getExpectedUserSuite(), "suite does not match");
        softAssert.assertEquals(expectedUser.getAddress().getCity(), TestDataReader.getExpectedUserCity(), "city does not match");
        softAssert.assertEquals(expectedUser.getAddress().getZipcode(), TestDataReader.getExpectedUserZipcode(), "zipcode does not match");
        softAssert.assertEquals(expectedUser.getAddress().getGeo().getLat(), TestDataReader.getExpectedUserLat(), "lat does not match");
        softAssert.assertEquals(expectedUser.getAddress().getGeo().getLng(), TestDataReader.getExpectedUserLng(), "lng does not match");
        softAssert.assertEquals(expectedUser.getPhone(), TestDataReader.getExpectedUserPhone(), "phone does not match");
        softAssert.assertEquals(expectedUser.getWebsite(), TestDataReader.getExpectedUserWebsite(), "website does not match");
        softAssert.assertEquals(expectedUser.getCompany().getName(), TestDataReader.getExpectedUserCompanyName(), "company name does not match");
        softAssert.assertEquals(expectedUser.getCompany().getCatchPhrase(), TestDataReader.getExpectedUserCatchPhrase(), "catchPhrase does not match");
        softAssert.assertEquals(expectedUser.getCompany().getBs(), TestDataReader.getExpectedUserBs(), "bs does not match");
        softAssert.assertAll();
    }

    @Test (priority = 2)
    public void getExpectedUserTest() {
        AqualityServices.getLogger().info("6. Send a GET request to retrieve the user with id=5 (/users/5).");
        Response response = ApiUtil.get(String.format("%s/%d", Endpoints.USERS.getPath(), TestDataReader.getExpectedUserId()));
        response.then().spec(Specifications.responseSpec(200));

        AqualityServices.getLogger().info("Compare the user data with the user data obtained");
        User user = response.as(User.class);
        softAssert = new SoftAssert();
        softAssert.assertEquals(user.getName(), expectedUser.getName(), "name does not match");
        softAssert.assertEquals(user.getUsername(), expectedUser.getUsername(), "username does not match");
        softAssert.assertEquals(user.getEmail(), expectedUser.getEmail(), "email does not match");
        softAssert.assertEquals(user.getAddress().getStreet(), expectedUser.getAddress().getStreet(), "street does not match");
        softAssert.assertEquals(user.getAddress().getSuite(), expectedUser.getAddress().getSuite(), "suite does not match");
        softAssert.assertEquals(user.getAddress().getCity(), expectedUser.getAddress().getCity(), "city does not match");
        softAssert.assertEquals(user.getAddress().getZipcode(), expectedUser.getAddress().getZipcode(), "zipcode does not match");
        softAssert.assertEquals(user.getAddress().getGeo().getLat(), expectedUser.getAddress().getGeo().getLat(), "lat does not match");
        softAssert.assertEquals(user.getAddress().getGeo().getLng(), expectedUser.getAddress().getGeo().getLng(), "lng does not match");
        softAssert.assertEquals(user.getPhone(), expectedUser.getPhone(), "phone does not match");
        softAssert.assertEquals(user.getWebsite(), expectedUser.getWebsite(), "website does not match");
        softAssert.assertEquals(user.getCompany().getName(), expectedUser.getCompany().getName(), "company name does not match");
        softAssert.assertEquals(user.getCompany().getCatchPhrase(), expectedUser.getCompany().getCatchPhrase(), "catchPhrase does not match");
        softAssert.assertEquals(user.getCompany().getBs(), expectedUser.getCompany().getBs(), "bs does not match");
        softAssert.assertAll();
    }
}
