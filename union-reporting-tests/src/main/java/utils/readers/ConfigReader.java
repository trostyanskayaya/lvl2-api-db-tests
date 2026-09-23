package utils.readers;

import aquality.selenium.core.utilities.JsonSettingsFile;

public class ConfigReader {

    private static final JsonSettingsFile settings = new JsonSettingsFile("settings.json");

    public static String getBaseUrl() {
        return settings.getValue("/baseUrl").toString();
    }

    public static String getApiBaseUrl() {
        return settings.getValue("/apiBaseUrl").toString();
    }

    private static String get(String key) {
        String property = System.getProperty(key);
        return property != null ? property : System.getenv(key);
    }

}