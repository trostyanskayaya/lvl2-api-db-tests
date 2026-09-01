package utils.readers;

import aquality.selenium.core.utilities.JsonSettingsFile;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class TestDataReader {
    private static final JsonSettingsFile testData = new JsonSettingsFile("testdata.json");

    public static int getEmailLength() {
        return (int) testData.getValue("/emailLength");
    }

    public static int getPasswordMinLength() {
        return (int) testData.getValue("/passwordMinLength");
    }

    public static int getInterestsCount() {
        return (int) testData.getValue("/interestsCount");
    }

    public static List<String> getTrapsInterests() {
        return Arrays.asList(testData.getValue("/trapsInterests").toString().split(","));
    }

    public static List<String> getTrapsDomains() {
        return Arrays.asList(testData.getValue("/trapsDomains").toString().split(","));
    }

    public static String getAvatarPath() {
        return testData.getValue("/avatarPath").toString();
    }

    public static LocalTime getTimerValue() {
        return LocalTime.parse(testData.getValue("/timerValue").toString(), DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
