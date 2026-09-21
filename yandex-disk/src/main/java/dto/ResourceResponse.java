package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceResponse {
    private String name;
    private String path;
    private String type;

    @JsonProperty("_embedded")
    private Embedded embedded;

    @Getter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Embedded {
        private List<ResourceResponse> items;
    }
}
