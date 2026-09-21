package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestData {
    private int fileNameLength;
    private int textLength;
    private String txtExtension;
    private String jpgExtension;
    private String testImageName;
    private int steps;
}
