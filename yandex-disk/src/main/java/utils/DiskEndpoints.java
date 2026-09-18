package utils;

import lombok.Getter;

@Getter
public enum DiskEndpoints {
    MOVE("/v1/disk/virtual-disks/resources/move"),
    UPLOAD("/v1/disk/resources/upload");

    private final String path;

    DiskEndpoints(String path) {
        this.path = path;
    }
}
