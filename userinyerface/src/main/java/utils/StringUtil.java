package utils;

import aquality.selenium.browser.AqualityServices;

public class StringUtil {
    private StringUtil() {}

    public static int getInt(String text) {
        AqualityServices.getLogger().debug("Получаю только цифры из строки '{}'", text);
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
