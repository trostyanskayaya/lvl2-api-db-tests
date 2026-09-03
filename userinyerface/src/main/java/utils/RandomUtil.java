package utils;
import aquality.selenium.browser.AqualityServices;
import utils.readers.TestDataReader;

import java.util.Random;

public class RandomUtil {
    private static final Random random = new Random();
    private static final char DIGIT_BASE = '0';
    private static final int DIGIT_RANGE = 10;

    private static final char LOWER_LATIN_BASE = 'a';
    private static final int LOWER_LATIN_RANGE = 26;

    private static final char UPPER_CYRILLIC_BASE = 'А';
    private static final int UPPER_CYRILLIC_RANGE = 32;

    private RandomUtil() {
    }

    private static String randomChars(int length, char base, int range) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append((char) (base + random.nextInt(range)));
        }
        return builder.toString();
    }

    public static String randomNumbers(int length) {
        AqualityServices.getLogger().debug("Составляю строку из случайных цифр длиной '{}'", length);
        return randomChars(length, DIGIT_BASE, DIGIT_RANGE);
    }

    public static String randomLowerLatin(int length) {
        AqualityServices.getLogger().debug("Составляю строку из случайных строчных символов латиницы");
        return randomChars(length, LOWER_LATIN_BASE, LOWER_LATIN_RANGE);
    }

    public static String randomUpperCyrillic(int length) {
        AqualityServices.getLogger().debug("Составляю строку из случайных прописных символов кириллицы длиной '{}'", length);
        return randomChars(length, UPPER_CYRILLIC_BASE, UPPER_CYRILLIC_RANGE);
    }

    public static String randomMixed(int length) {
        AqualityServices.getLogger().debug("Составляю строку из случайных символов длиной '{}'", length);
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append(randomMixedChar());
        }
        return builder.toString();
    }

    private static char randomMixedChar() {
        AqualityServices.getLogger().debug("Выбираю случайный символ");
        return switch (random.nextInt(3)) {
            case 0 -> (char) (DIGIT_BASE + random.nextInt(DIGIT_RANGE));
            case 1 -> (char) (LOWER_LATIN_BASE + random.nextInt(LOWER_LATIN_RANGE));
            default -> (char) (UPPER_CYRILLIC_BASE + random.nextInt(UPPER_CYRILLIC_RANGE));
        };
    }

    public static String mixedStr(String text) {
        AqualityServices.getLogger().debug("Перемешиваю строку");
        char[] chars = text.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }

    public static int randomIndex(int range) {
        return random.nextInt(range);
    }

    public static String generatePassword(char emailLetter) {
        String required = RandomUtil.randomUpperCyrillic(1)
                + RandomUtil.randomNumbers(1)
                + emailLetter;
        String others = randomMixed(TestDataReader.getPasswordMinLength() - required.length());
        return mixedStr(required + others);
    }
}
