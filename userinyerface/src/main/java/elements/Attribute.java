package elements;

public enum Attribute {
    FOR("for");

    private final String value;

    Attribute(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

}
