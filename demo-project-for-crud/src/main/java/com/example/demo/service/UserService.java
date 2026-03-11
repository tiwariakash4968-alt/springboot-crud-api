package com.example.demo.service;

import org.springframework.data.domain.Page;

import com.example.demo.request.UserRequest;
import com.example.demo.response.UserResponse;

public interface UserService {

	UserResponse createUser(UserRequest request);

	Page<UserResponse> getAllUsers(int page, int size);

	UserResponse getUserById(Long id);

	UserResponse updateUser(Long id, UserRequest request);

	void deleteUser(Long id);
    UserResponse getUserByEmail(String email);

}