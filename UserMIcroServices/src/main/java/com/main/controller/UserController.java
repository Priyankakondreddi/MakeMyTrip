package com.main.controller;

import java.net.HttpURLConnection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.main.globalExceptionHandling.InvalidUserDetailsException;
import com.main.globalExceptionHandling.UserNotFoundException;
import com.main.model.Users;
import com.main.responseDto.ResponseDto;
import com.main.service.UserService;
import com.main.utility.Constants;

@RestController
public class UserController {

	@Autowired
	private UserService userService;
	private Logger log = LoggerFactory.getLogger(UserController.class);

	@CrossOrigin(origins = "*")
	@PostMapping("/userRegister")
	public ResponseEntity<ResponseDto> userRegister(@RequestBody Users user) {
		log.debug("User Registration Method started");
		log.info("User Register method ");
		if (user != null) {
			if (user.getUserName() != null && user.getPassword() != null && !user.getUserName().isEmpty()
					&& !user.getPassword().isEmpty()) {
				Users registerUser = userService.registerUser(user);

				log.debug("User values are not null");
				return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"User Registered Successfully", registerUser));
			} else {
				log.error("user values are null");
				throw new InvalidUserDetailsException("UserName and Password should not be empty");
			}
		}

		log.info("User Register method ended");
		return ResponseEntity
				.ok(new ResponseDto(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User Registration failed"));

	}

	@PostMapping("/deleteUser/{userName}")
	public ResponseEntity<ResponseDto> deleteUser(@PathVariable String userName) {
		if (userName != null && !userName.isEmpty()) {

			Users user = userService.getUser(userName);
			if (user != null) {
				userService.deleteUser(userName);
			} else {
				throw new UserNotFoundException("Cannot find the user with " + userName);
			}

			return ResponseEntity.ok(
					new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "User deleted Successfully"));
		} else {
			throw new InvalidUserDetailsException("username should not be empty");
		}
	}

	@GetMapping("/getUser/{userName}")
	public ResponseEntity<ResponseDto> getUser(@PathVariable String userName) {
		if (userName != null && !userName.isEmpty()) {
			Users user = userService.getUser(userName);
			if (user != null) {
				userService.getUser(userName);
			} else {
				throw new UserNotFoundException("Cannot find the user with " + userName);
			}
			return ResponseEntity
					.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "User Found", user));
		} else {
			throw new InvalidUserDetailsException("username should not be empty");
		}
	}

	@PostMapping("/updateUser")
	public ResponseEntity<ResponseDto> updateUser(@RequestBody Users user) {
		if (user != null) {
			if (user.getUserName() != null && user.getPassword() != null && !user.getUserName().isEmpty()
					&& !user.getPassword().isEmpty()) {
				Users updateUser = userService.updateUser(user);
				return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"User updated Successfully", updateUser));
			} else {
				throw new InvalidUserDetailsException("UserName and Password should not be empty");
			}
		}
		return ResponseEntity
				.ok(new ResponseDto(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User Update failed"));
	}

	@GetMapping("/login/{userName}/{password}")
	public ResponseEntity<ResponseDto> login(@PathVariable String userName, @PathVariable String password) {
		try {
			if (userName == null && userName.isEmpty() && password == null && password.isEmpty()) {
				throw new InvalidUserDetailsException("Invalid User details");
			} else {
				Users user = userService.getUser(userName);
				if (user == null) {
					throw new UserNotFoundException("Cannot find the user with " + userName);
				} else {
					if (user.getPassword().equals(password)) {
						return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
								"Login Successfully", user));
					}
				}
			}
			return ResponseEntity
					.ok(new ResponseDto(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Login Failed"));
		} catch (NullPointerException e) {
			return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.FAILED,
					"User credentials should not be empty "));
		}
	}
}
