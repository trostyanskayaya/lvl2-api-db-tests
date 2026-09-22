package utils.enums;

import lombok.Getter;

@Getter
public enum ResourceDir {
    IMAGES("images/");

    private final String path;

    ResourceDir(String path) {
        this.path = path;
    }
}
