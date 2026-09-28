package utils;

import aquality.selenium.browser.AqualityServices;

public class StringUtil {
    private static final String ONLY_NUMBERS = "[^0-9]";
    private StringUtil() {}

    public static int extractNumber(String text) {
        String result = text.replaceAll(ONLY_NUMBERS, "");
        AqualityServices.getLogger().info(String.format("Extracted number: %s from text: '%s'", result, text));
        return Integer.parseInt(result);
    }
}
