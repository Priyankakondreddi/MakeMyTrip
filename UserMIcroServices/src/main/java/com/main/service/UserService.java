package com.main.service;

import com.main.model.Users;

import jakarta.transaction.Transactional;

public interface UserService {
	Users updateUser(Users user);

    @Transactional
	void deleteUser(String userName);

	Users getUser(String userName);

	Users registerUser(Users user);
}
