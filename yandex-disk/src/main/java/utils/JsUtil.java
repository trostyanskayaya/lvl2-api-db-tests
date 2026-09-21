package utils;

import aquality.selenium.browser.AqualityServices;
import org.openqa.selenium.JavascriptExecutor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class JsUtil {
    private JsUtil() {}

    public static Object executeScript(String scriptName, Object... args) {
        try (var is = JsUtil.class.getClassLoader()
                .getResourceAsStream(String.format("js/%s", scriptName))) {
            if (is == null) {
                throw new RuntimeException(String.format("JS script not found: %s", scriptName));
            }
            String script = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            return ((JavascriptExecutor) AqualityServices.getBrowser().getDriver())
                    .executeScript(script, args);
        } catch (IOException e) {
            throw new RuntimeException(String.format("Failed to read JS script: %s", scriptName));
        }
    }
}
