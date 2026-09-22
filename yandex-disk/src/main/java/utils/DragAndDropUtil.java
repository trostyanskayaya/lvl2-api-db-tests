package utils;

import aquality.selenium.browser.AqualityServices;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropUtil {
    private static final int DRAG_AND_DROP_STEPS = 10;

    private DragAndDropUtil(){}

    public static void dragAndDropSteps(WebElement source, WebElement target) {
        int startX = source.getLocation().getX() + source.getSize().getWidth() / 2;
        int startY = source.getLocation().getY() + source.getSize().getHeight() / 2;
        int endX = target.getLocation().getX() + target.getSize().getWidth() / 2;
        int endY = target.getLocation().getY() + target.getSize().getHeight() / 2;

        Actions actions = new Actions(AqualityServices.getBrowser().getDriver());
        actions.moveToElement(source).clickAndHold();

        for (int i = 1; i <= DRAG_AND_DROP_STEPS; i++) {
            int x = startX + (endX - startX) * i / DRAG_AND_DROP_STEPS;
            int y = startY + (endY - startY) * i / DRAG_AND_DROP_STEPS;
            actions.moveByOffset(
                    x - (startX + (endX - startX) * (i - 1) / DRAG_AND_DROP_STEPS),
                    y - (startY + (endY - startY) * (i - 1) / DRAG_AND_DROP_STEPS));
        }
        actions.release().perform();
    }
}
