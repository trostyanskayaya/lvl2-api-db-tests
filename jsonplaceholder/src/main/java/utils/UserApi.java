package utils;

import models.User;

public class UserApi {
    public ApiResponse<User[]> getAll() {
        return new ApiResponse<>(ApiUtil.get(Endpoints.USERS.getPath()), User[].class);
    }

    public ApiResponse<User> getById(int id) {
        return new ApiResponse<>(ApiUtil.get(String.format("%s/%d", Endpoints.USERS.getPath(), id)), User.class);
    }
}
