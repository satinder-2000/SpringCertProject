package com.example.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.entities.User;
import com.example.entities.repositories.UserRepository;
import com.example.exceptions.ProjectException;
import com.example.services.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping(path = "/user")
public class UserController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private UserService userService;
	
	@GetMapping(path = "/add")
	public String showForm(User user) {
		return "form";
	}
	
	@PostMapping(path ="/add")
	public @ResponseBody String addNewUser(@RequestParam String name, 
			@RequestParam String email) {
		
		User user = new User();
		user.setName(name);
		user.setEmail(email);
		try {
			userService.registerUser(user);
		} catch (ProjectException ex) {
			ex.printStackTrace();
			return "redirect:/userRegError";
		}
		return "Saved";
	}
	
	
	public String getMethodName(@RequestParam String param) {
		return new String();
	}
	
	@GetMapping(path = "/all")
	public @ResponseBody Iterable<User> getAllUsers(){
		return userRepository.findAll();
	}

}
