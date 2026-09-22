package utils.enums;

import lombok.Getter;

@Getter
public enum ContentTypes {
    IMAGE_JPEG("image/jpeg");

    private final String value;

    ContentTypes(String value) {
        this.value = value;
    }
}
