package models;

import java.util.List;

public record UserListResponse(
        int page,
        int size,
        int total,
        List<User> data
) { }
