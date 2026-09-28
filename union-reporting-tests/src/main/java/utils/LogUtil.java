package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LogUtil {
    private LogUtil() {}

    public static String readLogContent(String methodName) {
        try {
            return Files.readString(Path.of(String.format("logs/%s.log", methodName)));
        } catch (IOException ioException) {
            return "Failed to read log file";
        }
    }
}
