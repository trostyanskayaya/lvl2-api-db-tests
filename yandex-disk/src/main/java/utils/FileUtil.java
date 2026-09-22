package utils;

import java.io.IOException;
import java.io.InputStream;

public class FileUtil {
    private FileUtil() {}

    public static byte[] readFileAsBytes(String fileName) {
        try (InputStream is = FileUtil.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) {
                throw new RuntimeException(String.format("File not found: %s", fileName));
            }
            return is.readAllBytes();
        } catch (IOException ioException) {
            throw new RuntimeException(String.format("Failed to read file: %s", fileName));
        }
    }
}
