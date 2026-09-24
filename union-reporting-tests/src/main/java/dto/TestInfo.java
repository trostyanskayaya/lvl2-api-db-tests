package dto;

import lombok.Getter;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

@Getter
public class TestInfo {
    private static final DateTimeFormatter FLEXIBLE_DATE_FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern("yyyy-MM-dd HH:mm:ss")
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();
    private static final DateTimeFormatter FLEXIBLE_TIME_FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern("HH:mm:ss")
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();

    private String name;
    private String method;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalTime duration;

    public TestInfo(String name, String method, String status,
                    String startTime, String endTime, String duration) {
        this.name = name;
        this.method = method;
        this.status = status;
        this.startTime = parseDateTime(startTime);
        this.endTime = parseDateTime(endTime);
        this.duration = parseTime(duration);
    }

    private static LocalDateTime parseDateTime(String value) {
        if (value == null || value.isBlank()) return null;
        String normalized = value.replace('/', '-').trim();
        return LocalDateTime.parse(value, FLEXIBLE_DATE_FORMATTER);
    }

    private static LocalTime parseTime(String value) {
        if (value == null || value.isBlank()) return null;
        return LocalTime.parse(value, FLEXIBLE_TIME_FORMATTER);
    }
}