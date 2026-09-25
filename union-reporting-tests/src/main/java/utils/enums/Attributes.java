package utils.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Attributes {
    SEARCH("search"),
    SRC("src");

    private final String value;
}
