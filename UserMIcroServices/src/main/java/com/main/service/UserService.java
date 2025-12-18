package com.main.service;

import com.main.model.Users;

public interface UserService {
	Users updateUser(Users user);

	void deleteUser(String userName);

	Users getUser(String userName);

	Users registerUser(Users user);
}
