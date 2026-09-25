package dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import utils.DateTimeFormats;
import java.time.LocalDateTime;
import java.time.LocalTime;

@EqualsAndHashCode
@ToString
@Getter
public class TestInfo {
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
        return LocalDateTime.parse(value.trim(), DateTimeFormats.DISPLAY_DATE_TIME);
    }

    private static LocalTime parseTime(String value) {
        if (value == null || value.isBlank()) return null;
        return LocalTime.parse(value.trim(), DateTimeFormats.DISPLAY_TIME);
    }
}