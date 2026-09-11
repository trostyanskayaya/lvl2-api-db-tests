package utils;

import aquality.selenium.browser.AqualityServices;

import java.util.Random;

public class RandomUtil {
    private static final Random random = new Random();
    private static final char LOWER_LATIN_BASE = 'a';
    private static final int LOWER_LATIN_RANGE = 26;

    private RandomUtil(){}

    private static String randomChars(int length, char base, int range) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append((char) (base + random.nextInt(range)));
        }
        return builder.toString();
    }

    public static String randomLowerLatin(int length) {
        AqualityServices.getLogger().debug("Составляю строку из случайных строчных символов латиницы");
        return randomChars(length, LOWER_LATIN_BASE, LOWER_LATIN_RANGE);
    }

    public static int randomInt(int max) {
        return random.nextInt(max);
    }
}