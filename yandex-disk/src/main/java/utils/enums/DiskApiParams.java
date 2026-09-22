package utils.enums;

import lombok.Getter;

@Getter
public enum DiskApiParams {
    PATH("path"),
    OVERWRITE("overwrite"),
    FROM("from");

    private final String value;

    DiskApiParams(String value) {
        this.value = value;
    }
}
