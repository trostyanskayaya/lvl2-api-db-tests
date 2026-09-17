package utils;

import aquality.selenium.browser.AqualityServices;
import utils.readers.TestDataReader;

import java.util.Random;

public class RandomUtil {
    private static final Random random = new Random();
    private static final char LOWER_LATIN_BASE = 'a';
    private static final int LOWER_LATIN_RANGE = 26;

    private RandomUtil() {}

    private static String randomChars(int length, char base, int range) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append((char) (base + random.nextInt(range)));
        }
        return builder.toString();
    }

    public static String randomLowerLatin(int length) {
        AqualityServices.getLogger().debug("Generating random lower latin string");
        return randomChars(length, LOWER_LATIN_BASE, LOWER_LATIN_RANGE);
    }

    public static String generateFileName(String extension) {
        return String.format("%s%s", randomLowerLatin(TestDataReader.getTestData().getFileNameLength()), extension);
    }

    public static String generateText() {
        return randomLowerLatin(TestDataReader.getTestData().getTextLength());
    }
}
