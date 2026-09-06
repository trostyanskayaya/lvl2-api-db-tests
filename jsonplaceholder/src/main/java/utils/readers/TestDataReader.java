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
}