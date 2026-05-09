package com.cat.user.service.service;

import com.cat.user.service.dto.CreateUserRequest;
import com.cat.user.service.dto.UserResponse;

public interface UserService {

	UserResponse create(CreateUserRequest request);
}
