package utils;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class EnvironmentUtil {
    private EnvironmentUtil(){}

    public static String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException unknownHostException) {
            return "unknown";
        }
    }
}
