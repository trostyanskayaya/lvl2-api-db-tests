package utils;

public class UrlUtil {
    private UrlUtil(){}

    public static String buildAuthUrl(String baseUrl, String login, String password) {
        return baseUrl.replace("://", String.format("://%s:%s@", login, password));
    }
}
