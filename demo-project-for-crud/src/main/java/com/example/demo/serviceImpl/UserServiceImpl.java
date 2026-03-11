package com.example.demo.serviceImpl;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.request.UserRequest;
import com.example.demo.response.UserResponse;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	@Override
	public UserResponse createUser(UserRequest request) {

		if (userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("Email already exists");
		}

		User user = new User();
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());
		user.setAddress(request.getAddress());
		user.setCity(request.getCity());
		user.setState(request.getState());
		user.setCountry(request.getCountry());
		user.setPostalCode(request.getPostalCode());
		user.setCreatedAt(LocalDateTime.now());

		User savedUser = userRepository.save(user);

		return mapToResponse(savedUser);
	}

	@Override
	public Page<UserResponse> getAllUsers(int page, int size) {

		Pageable pageable = PageRequest.of(page, size);

		Page<User> users = userRepository.findAll(pageable);

		return users.map(this::mapToResponse);
	}

	@Override
	public UserResponse getUserById(Long id) {

		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		return mapToResponse(user);
	}

	@Override
	public UserResponse updateUser(Long id, UserRequest request) {

		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());
		user.setAddress(request.getAddress());
		user.setCity(request.getCity());
		user.setState(request.getState());
		user.setCountry(request.getCountry());
		user.setPostalCode(request.getPostalCode());
		user.setUpdatedAt(LocalDateTime.now());

		User updatedUser = userRepository.save(user);

		return mapToResponse(updatedUser);
	}

	@Override
	public void deleteUser(Long id) {

		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		userRepository.delete(user);
	}

	@Override
	public UserResponse getUserByEmail(String email) {

		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found with email: " + email));

		return mapToResponse(user);
	}

	private UserResponse mapToResponse(User user) {

		UserResponse response = new UserResponse();

		response.setId(user.getId());
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setCity(user.getCity());
		response.setCountry(user.getCountry());
		response.setCreatedAt(user.getCreatedAt());

		return response;
	}
}