package com.main.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.globalExceptionHandling.InvalidUserDetailsException;
import com.main.model.Users;
import com.main.responseDto.ResponseDto;
import com.main.service.UserService;
import com.main.utility.Constants;

@RestController
public class UserController {

	@Autowired
	private UserService userService;
	@CrossOrigin(origins="*")
	@PostMapping("/userRegister")
	public ResponseEntity<ResponseDto> userRegister(@RequestBody Users user) {
		if (user != null) {
			if (user.getUserName() != null && user.getPassword() != null && !user.getUserName().isEmpty()
					&& !user.getPassword().isEmpty()) {
				Users registerUser = userService.registerUser(user);
				return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"User Registered Successfully", registerUser));
			}else {
				throw new InvalidUserDetailsException("UserName and Password should not be empty");
			}
		}
		return ResponseEntity.ok(new ResponseDto(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
				"User Registration failed"));
	}
}
