package utils;

import aquality.selenium.browser.AqualityServices;

public class StringUtil {
    private StringUtil() {}

    public static int extractNumber(String text) {
        String result = text.replaceAll("[^0-9]", "");
        AqualityServices.getLogger().info(String.format("Extracted number: %s from text: '%s'", result, text));
        return Integer.parseInt(result);
    }
}
