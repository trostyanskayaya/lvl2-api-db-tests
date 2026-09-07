package utils.readers;
import aquality.selenium.core.utilities.JsonSettingsFile;

public class TestDataReader {
    private static final JsonSettingsFile testData = new JsonSettingsFile("testdata.json");

    public static int getPostId() {
        return (int) testData.getValue("/postId");
    }

    public static int getPostIdError() {
        return (int) testData.getValue("/postIdError");
    }

    public static int getPostUserId() {
        return (int) testData.getValue("/postUserId");
    }

    public static int getNonExistentPostId() {
        return (int) testData.getValue("/nonExistentPostId");
    }

    public static int getTitleLength() {
        return (int) testData.getValue("/titleLength");
    }

    public static int getBodyLength() {
        return (int) testData.getValue("/bodyLength");
    }

    public static int getCreatePostUserId() {
        return (int) testData.getValue("/createPostUserId");
    }

    public static int getExpectedUserId() {
        return (int) testData.getValue("/expectedUser/id");
    }

    public static String getExpectedUserName() {
        return testData.getValue("/expectedUser/name").toString();
    }

    public static String getExpectedUserUsername() {
        return testData.getValue("/expectedUser/username").toString();
    }

    public static String getExpectedUserEmail() {
        return testData.getValue("/expectedUser/email").toString();
    }

    public static String getExpectedUserPhone() {
        return testData.getValue("/expectedUser/phone").toString();
    }

    public static String getExpectedUserWebsite() {
        return testData.getValue("/expectedUser/website").toString();
    }

    public static String getExpectedUserStreet() {
        return testData.getValue("/expectedUser/address/street").toString();
    }

    public static String getExpectedUserSuite() {
        return testData.getValue("/expectedUser/address/suite").toString();
    }

    public static String getExpectedUserCity() {
        return testData.getValue("/expectedUser/address/city").toString();
    }

    public static String getExpectedUserZipcode() {
        return testData.getValue("/expectedUser/address/zipcode").toString();
    }

    public static double getExpectedUserLat() {
        return (double) testData.getValue("/expectedUser/address/geo/lat");
    }

    public static double getExpectedUserLng() {
        return (double) testData.getValue("/expectedUser/address/geo/lng");
    }

    public static String getExpectedUserCompanyName() {
        return testData.getValue("/expectedUser/company/name").toString();
    }

    public static String getExpectedUserCatchPhrase() {
        return testData.getValue("/expectedUser/company/catchPhrase").toString();
    }

    public static String getExpectedUserBs() {
        return testData.getValue("/expectedUser/company/bs").toString();
    }
}