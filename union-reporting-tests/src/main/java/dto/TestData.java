package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestData {
    private int variant;
    private String projectName;
    private String testsSortedBy;
    private String myTestName;
    private String methodName;
    private String env;
    private String myProjectName;
}
