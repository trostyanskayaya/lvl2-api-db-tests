package tests;

import aquality.selenium.browser.AqualityServices;
import base.PostBase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import db.entities.StatusEntity;
import db.repositories.StatusRep;
import io.restassured.http.ContentType;
import dto.Post;
import dto.PostCreate;
import dto.TestData;
import dto.User;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.*;
import utils.readers.TestDataReader;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PostUserTest extends PostBase {
    private SoftAssert softAssert;
    private final TestData testData = TestDataReader.getTestData();
    private final PostApi postApi = new PostApi();
    private final UserApi userApi = new UserApi();
    private User expectedUser;
    private final StatusRep statusRep = new StatusRep();

    @Test
    public void testFindAll() {
        List<StatusEntity> statuses = statusRep.findAll();
        Assert.assertFalse(statuses.isEmpty(), "Status list should not be empty");
        statuses.forEach(s -> System.out.println(s.getId() + " - " + s.getName()));
    }

    @Test
    public void jsonPlaceholderTest() {
        AqualityServices.getLogger().info("1. Send a GET request to retrieve all posts.");
        ApiResponse<Post[]> allPostsResponse = postApi.getAll();
        Assert.assertEquals(allPostsResponse.getStatusCode(), HttpStatus.SC_OK);
        Assert.assertTrue(allPostsResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");
        List<Post> posts = Arrays.asList(allPostsResponse.getBody());
        Assert.assertFalse(posts.isEmpty(), "The list of posts is empty");
        List<Post> sortedPosts = posts.stream().sorted(Comparator.comparingInt(Post::getId))
                .collect(Collectors.toList());
        Assert.assertEquals(posts, sortedPosts, "Messages are not sorted in ascending order (by ID)");

        AqualityServices.getLogger().info("2. Send a GET request to retrieve the post.");
        ApiResponse<Post> postResponse = postApi.getById(testData.getPostId());
        Assert.assertEquals(postResponse.getStatusCode(), HttpStatus.SC_OK);
        Assert.assertTrue(postResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");

        Post post = postResponse.getBody();
        softAssert = new SoftAssert();
        softAssert.assertEquals((int) post.getUserId(), testData.getPostUserId(),
                String.format("The userId does not match the expected one: %d", testData.getPostUserId()));
        softAssert.assertEquals((int) post.getId(), testData.getPostId(),
                String.format("The ID does not match the expected one: %d", testData.getPostId()));
        softAssert.assertFalse(post.getTitle().isEmpty(), "The title is empty");
        softAssert.assertFalse(post.getBody().isEmpty(), "The body is empty");
        softAssert.assertAll();

        AqualityServices.getLogger().info("3. Send a GET request to retrieve the post.");
        ApiResponse<Post> errorResponse = postApi.getById(testData.getPostIdError());
        Assert.assertEquals(errorResponse.getStatusCode(), HttpStatus.SC_NOT_FOUND);
        Assert.assertTrue(errorResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");
        try {
            Map<String, Object> body = new ObjectMapper().readValue(errorResponse.getEmptyResponse().body().asString(), Map.class);
            Assert.assertTrue(body.isEmpty(), "Response body is not empty");
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse response body", e);
        }

        AqualityServices.getLogger().info("4. Send a POST request to create " +
                "a message with a random body and a random title.");
        PostCreate createPost = new PostCreate(testData.getCreatePostUserId(),
                RandomUtil.randomLowerLatin(testData.getTitleLength()),
                RandomUtil.randomLowerLatin(testData.getBodyLength()));
        ApiResponse<Post> createResponse = postApi.create(createPost);
        Assert.assertEquals(createResponse.getStatusCode(), HttpStatus.SC_CREATED);
        Assert.assertTrue(createResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");
        Post createdPost = createResponse.getBody();
        softAssert = new SoftAssert();
        softAssert.assertEquals(createPost.getTitle(), createdPost.getTitle(), "title does not match");
        softAssert.assertEquals(createPost.getBody(), createdPost.getBody(), "body does not match");
        softAssert.assertEquals(createPost.getUserId(), createdPost.getUserId(), "userId does not match");
        softAssert.assertNotNull(createdPost.getId(), "id is not present");
        softAssert.assertAll();
        addCreatedPostId(createdPost.getId());

        AqualityServices.getLogger().info("5. Send a GET request to retrieve all users.");
        ApiResponse<User[]> allUsersResponse  = userApi.getAll();
        Assert.assertEquals(allUsersResponse.getStatusCode(), HttpStatus.SC_OK);
        Assert.assertTrue(allUsersResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");
        List<User> users = Arrays.asList(allUsersResponse.getBody());
        Assert.assertFalse(users.isEmpty(), "The list of users is empty");
        AqualityServices.getLogger().info(String.format("get the expected user c id=%s", testData.getExpectedUser().getId()));
        for (User user : users) {
            if (user.getId().equals(testData.getExpectedUser().getId())) {
                expectedUser = user;
                break;
            }
        }
        Assert.assertNotNull(expectedUser, String.format("User with id=%s not found", testData.getExpectedUser().getId()));
        AqualityServices.getLogger().info("verify the expected user data");
        Assert.assertEquals(expectedUser, testData.getExpectedUser(), "User data does not match");

        AqualityServices.getLogger().info("6. Send a GET request to retrieve the user.");
        ApiResponse<User> userResponse = userApi.getById(testData.getExpectedUser().getId());
        Assert.assertEquals(userResponse.getStatusCode(), HttpStatus.SC_OK);
        Assert.assertTrue(userResponse.getContentType().contains(ContentType.JSON.toString()), "Response is not JSON");
        AqualityServices.getLogger().info("Compare the user data with the user data obtained");
        User user = userResponse.getBody();
        Assert.assertEquals(user, expectedUser, "User data does not match");

    }
}