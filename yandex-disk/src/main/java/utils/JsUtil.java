package utils;

import aquality.selenium.browser.AqualityServices;
import org.openqa.selenium.JavascriptExecutor;
import utils.enums.JsScript;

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
        } catch (IOException ioException) {
            throw new RuntimeException(String.format("Failed to read JS script: %s", scriptName));
        }
    }

    public static void executeScript(JsScript script, Object... args) {
        AqualityServices.getLogger().info(String.format("Executing JS script: %s", script.getFileName()));
        executeScript(script.getFileName(), args);
    }
}
