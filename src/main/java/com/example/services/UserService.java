package com.example.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entities.User;
import com.example.entities.repositories.UserRepository;

@Service
public class UserService {
	
	private Logger LOGGER = LoggerFactory.getLogger(UserService.class);
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private EmailService emailService;
	
	public User registerUser(User user) {
		userRepository.save(user);
		//at this stage user should have an Id assigned. Let's log it.
		LOGGER.info(String.format("User %d added successfully", user.getId()));
		//send the email now
		emailService.sendUserRegisterEmail(user);
		return user;
	}
	
	
	

}
