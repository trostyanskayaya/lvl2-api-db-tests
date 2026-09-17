package utils;

import lombok.Getter;

@Getter
public enum DiskApiParams {
    PATH("path"),
    OVERWRITE("overwrite");

    private final String value;

    DiskApiParams(String value) {
        this.value = value;
    }
}
