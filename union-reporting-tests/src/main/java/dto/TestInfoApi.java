package dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class TestInfoApi {
    private static final String DATE_FORMATTER = "yyyy-MM-dd HH:mm:ss.S";
    private static final String TIME_FORMATTER = "HH:mm:ss.SSS";

    private String name;
    private String method;
    private String status;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DATE_FORMATTER)
    private LocalDateTime startTime;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DATE_FORMATTER)
    private LocalDateTime endTime;

    @JsonFormat(pattern = TIME_FORMATTER)
    private LocalTime duration;

    public boolean matches(TestInfo uiTest) {
        return name.equalsIgnoreCase(uiTest.getName())
                && method.equalsIgnoreCase(uiTest.getMethod())
                && status.equalsIgnoreCase(uiTest.getStatus())
                && Objects.equals(startTime, uiTest.getStartTime())
                && Objects.equals(endTime, uiTest.getEndTime())
                && Objects.equals(duration, uiTest.getDuration());
    }
}