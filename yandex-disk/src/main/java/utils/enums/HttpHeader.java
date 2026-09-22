package utils.enums;

import lombok.Getter;

@Getter
public enum HttpHeader {
    AUTHORIZATION("Authorization", "OAuth %s");

    private final String headerName;
    private final String valueTemplate;

    HttpHeader(String headerName, String valueTemplate) {
        this.headerName = headerName;
        this.valueTemplate = valueTemplate;
    }

    public String formatValue(String... args) {
        return String.format(valueTemplate, (Object[]) args);
    }
}
