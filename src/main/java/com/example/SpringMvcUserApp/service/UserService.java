package com.example.SpringMvcUserApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringMvcUserApp.entity.User;
import com.example.SpringMvcUserApp.repository.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;

	public Boolean registerUser(User user) {
		
		User u = userRepository.findByUsername(user.getUsername());
		
		if(u==null) { //user not exist
			userRepository.save(user);
			return false; 
		}
		
		else return true;
		
	}


	public User getUsrById(Long id) {


			User user = userRepository.findById(id).orElse(null);
			return user;

	}

	public List<User> getAllUsers() {

		return userRepository.findAll();
	}
}
