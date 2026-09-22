package utils.enums;

import lombok.Getter;

@Getter
public enum Expansion {
    TXT(".txt"),
    JPG(".jpg");

    private final String exeption;

    Expansion(String exeption){
        this.exeption = exeption;
    }
}
