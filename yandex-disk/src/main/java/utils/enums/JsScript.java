package utils.enums;

import lombok.Getter;

@Getter
public enum JsScript {
    SCROLL_TO_CENTER("scrollToElementCenter.js");

    private final String fileName;

    JsScript(String fileName) {
        this.fileName = fileName;
    }
}
