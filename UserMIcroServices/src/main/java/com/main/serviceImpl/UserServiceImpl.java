package com.main.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.Users;
import com.main.repository.UserRepository;
import com.main.service.UserService;

import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;

	@Override
	public Users registerUser(Users user) {
		Users register = userRepo.save(user);
		return register;
	}

	@Override
	public Users updateUser(Users user) {
		String userName = user.getUserName();
		Users update = getUser(userName);
		update.setPassword(user.getPassword());
		update.setPhone(user.getPhone());
		update.setEmail(user.getEmail());
		return userRepo.save(update);
	}

	@Override
    @Transactional
	public void deleteUser(String userName) {
		userRepo.deleteByUserName(userName);
	}

	@Override
	public Users getUser(String userName) {
		log.info("Getting user details");
		Users user=userRepo.findByUserName(userName);
		log.info("Selected user details");
		return user;
	}



}
