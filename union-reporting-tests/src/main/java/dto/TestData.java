package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestData {
    private int variant;
    private String projectName;
    private String testName;
    private String methodName;
    private String env;
}
