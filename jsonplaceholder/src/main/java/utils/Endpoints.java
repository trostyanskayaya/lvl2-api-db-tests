package utils;

public enum Endpoints {
    POSTS("/posts"),
    USERS("/users");

    private final String path;

    Endpoints(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
