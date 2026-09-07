package tests;

import aquality.selenium.browser.AqualityServices;
import base.PostTestBase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import models.Post;
import models.PostCreate;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.ApiUtil;
import utils.Endpoints;
import utils.Specifications;
import utils.RandomUtil;
import utils.readers.TestDataReader;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class PostTest extends PostTestBase {
    private SoftAssert softAssert;

    @Test (priority = 1)
    public void getAllPostsTest() {
        AqualityServices.getLogger().info("1. Send a GET request to retrieve all posts (/posts).");
        Response response = ApiUtil.get(Endpoints.POSTS.getPath());
        response.then().spec(Specifications.responseSpec(200));
        Assert.assertTrue(response.contentType().contains("application/json"), "Response is not JSON");
        List<Post> posts = Arrays.asList(response.as(Post[].class));
        Assert.assertFalse(posts.isEmpty(), "The list of posts is empty");

        for (int i = 0; i < posts.size() - 1; i++) {
            Assert.assertTrue(posts.get(i).getId() < posts.get(i+1).getId(),
                    "Messages are not sorted in ascending order (by ID)");
        }

    }

    @Test (priority = 2)
    public void getPostTest() {
        AqualityServices.getLogger().info("2. Send a GET request to retrieve the post with id=99 (/posts/99).");
        Response response = ApiUtil.get(String.format("%s/%d", Endpoints.POSTS.getPath(),  TestDataReader.getPostId()));
        response.then().spec(Specifications.responseSpec(200));
        Assert.assertTrue(response.contentType().contains("application/json"), "Response is not JSON");

        Post post = response.as(Post.class);
        softAssert = new SoftAssert();
        softAssert.assertEquals((int) post.getUserId(), TestDataReader.getPostUserId(),
                String.format("The userId does not match the expected one: %d", TestDataReader.getPostUserId()));
        softAssert.assertEquals((int) post.getId(), TestDataReader.getPostId(),
                String.format("The ID does not match the expected one: %d", TestDataReader.getPostId()));
        softAssert.assertFalse(post.getTitle().isEmpty(), "The title is empty");
        softAssert.assertFalse(post.getBody().isEmpty(), "The body is empty");
        softAssert.assertAll();
    }

    @Test (priority = 3)
    public void getPostErrorTest() {
        AqualityServices.getLogger().info("3. Send a GET request to retrieve the post with id=150 (/posts/150).");
        Response response = ApiUtil.get(String.format("%s/%d", Endpoints.POSTS.getPath(), TestDataReader.getPostIdError()));
        response.then().spec(Specifications.responseSpec(404));
        Assert.assertTrue(response.contentType().contains("application/json"), "Response is not JSON");

        try {
            Map<String, Object> body = new ObjectMapper().readValue(response.body().asString(), Map.class);
            Assert.assertTrue(body.isEmpty(), "Response body is not empty");
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse response body", e);
        }
    }

    @Test (priority = 4)
    public void createRandomPostTest() {
        AqualityServices.getLogger().info("4. Send a POST request to create " +
                "a message with a random body and a random title (/posts).");
        PostCreate createPost = new PostCreate(TestDataReader.getCreatePostUserId(),
                RandomUtil.randomLowerLatin(TestDataReader.getTitleLength()),
                RandomUtil.randomLowerLatin(TestDataReader.getBodyLength()));

        Response response = ApiUtil.post(Endpoints.POSTS.getPath(), createPost);
        response.then().spec(Specifications.responseSpec(201));
        Assert.assertTrue(response.contentType().contains("application/json"), "Response is not JSON");


        Post post = response.as(Post.class);
        softAssert = new SoftAssert();
        softAssert.assertEquals(createPost.getTitle(), post.getTitle(), "title does not match");
        softAssert.assertEquals(createPost.getBody(), post.getBody(), "body does not match");
        softAssert.assertEquals(createPost.getUserId(), post.getUserId(), "userId does not match");
        softAssert.assertNotNull(post.getId(), "id is not present");
        softAssert.assertAll();
        addCreatedPostId(post.getId());
    }
}
