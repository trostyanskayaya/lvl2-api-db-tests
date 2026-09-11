package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestData {
    private int postId;
    private int postIdError;
    private int postUserId;
    private int titleLength;
    private int bodyLength;
    private int createPostUserId;
    private User expectedUser;
    private String projectName;
    private String authorName;
    private String authorLogin;
    private String authorEmail;
    private String env;
    private int mockMaxSeconds;
}