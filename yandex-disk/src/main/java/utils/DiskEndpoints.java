package utils;

import lombok.Getter;

@Getter
public enum DiskEndpoints {
    UPLOAD("/v1/disk/resources/upload");

    private final String path;

    DiskEndpoints(String path) {
        this.path = path;
    }
}
