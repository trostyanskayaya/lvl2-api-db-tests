package utils.enums;

import lombok.Getter;

@Getter
public enum DiskEndpoints {
    MOVE("/v1/disk/resources/move"),
    UPLOAD("/v1/disk/resources/upload"),
    RESOURCES("/v1/disk/resources"),
    TRASH_RESOURCES("/v1/disk/trash/resources"),
    TRASH_RESTORE("/v1/disk/trash/resources/restore");

    private final String path;

    DiskEndpoints(String path) {
        this.path = path;
    }
}
