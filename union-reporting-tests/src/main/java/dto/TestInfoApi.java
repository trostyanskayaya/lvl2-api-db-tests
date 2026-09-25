package dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import utils.DateTimeFormats;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class TestInfoApi {

    private String name;
    private String method;
    private String status;

    @JsonFormat(pattern = DateTimeFormats.DISPLAY_DATE_TIME_WITH_FRACTION_PATTERN)
    private LocalDateTime startTime;

    @JsonFormat(pattern = DateTimeFormats.DISPLAY_DATE_TIME_WITH_FRACTION_PATTERN)
    private LocalDateTime endTime;

    @JsonFormat(pattern = DateTimeFormats.DISPLAY_TIME_PATTERN)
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