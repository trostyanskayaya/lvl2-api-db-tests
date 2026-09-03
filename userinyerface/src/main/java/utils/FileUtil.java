package utils;

import utils.readers.TestDataReader;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;

public class FileUtil {
    private FileUtil() {}

    public static void uploadAvatar(String path) {
        try {
            String filePath = Path.of(Objects.requireNonNull(
                    FileUtil.class.getClassLoader().getResource(path)).toURI()).toString();

            Robot robot = new Robot();

            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            robot.delay(TestDataReader.getUploadDelayMs());
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (URISyntaxException | AWTException e) {
            throw new RuntimeException("Ошибка при загрузке файла", e);
        }
    }
}
