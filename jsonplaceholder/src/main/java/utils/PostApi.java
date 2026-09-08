package utils;

import models.Post;
import models.PostCreate;

public class PostApi {
    public ApiResponse<Post[]> getAll() {
        return new ApiResponse<>(ApiUtil.get(Endpoints.POSTS.getPath()), Post[].class);
    }

    public ApiResponse<Post> getById(int id) {
        return new ApiResponse<>(ApiUtil.get(String.format("%s/%d", Endpoints.POSTS.getPath(), id)), Post.class);
    }

    public ApiResponse<Post> create(PostCreate post) {
        return new ApiResponse<>(ApiUtil.post(Endpoints.POSTS.getPath(), post), Post.class);
    }
}
