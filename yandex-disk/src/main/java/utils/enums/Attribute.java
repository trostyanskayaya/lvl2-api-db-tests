package utils.enums;

import lombok.Getter;

@Getter
public enum Attribute {
    SRC("src");

    private final String value;


    Attribute(String value) {
        this.value = value;
    }
}
