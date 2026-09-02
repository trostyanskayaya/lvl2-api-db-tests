package utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StringUtil {
    private static final Logger log = LoggerFactory.getLogger(StringUtil.class);

    private StringUtil() {}

    public static int getInt(String text) {
        log.debug("Получаю только цифры из строки '{}'", text);
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
