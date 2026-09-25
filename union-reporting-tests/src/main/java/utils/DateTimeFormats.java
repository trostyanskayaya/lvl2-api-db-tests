package utils;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

public class DateTimeFormats {
    private DateTimeFormats() {}

    public static final String SERVER_INPUT_PATTERN = "yyyy/MM/dd HH:mm:ss";
    public static final String DISPLAY_DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String DISPLAY_DATE_TIME_WITH_FRACTION_PATTERN = "yyyy-MM-dd HH:mm:ss.S";
    public static final String DISPLAY_TIME_PATTERN = "HH:mm:ss.SSS";

    public static final DateTimeFormatter SERVER_INPUT =
            DateTimeFormatter.ofPattern(SERVER_INPUT_PATTERN);

    public static final DateTimeFormatter DISPLAY_DATE_TIME = new DateTimeFormatterBuilder()
            .appendPattern(DISPLAY_DATE_TIME_PATTERN)
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();

    public static final DateTimeFormatter DISPLAY_TIME = new DateTimeFormatterBuilder()
            .appendPattern("HH:mm:ss")
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();
}
