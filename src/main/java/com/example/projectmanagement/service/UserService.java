package com.example.projectmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projectmanagement.entitty.UserEntity;
import com.example.projectmanagement.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	public List<UserEntity> getAllUsers() {
		return userRepository.findAll();
	}

	public UserEntity getUserById(Long id) {
		return userRepository.findById(id).orElseThrow();
	}

	public UserEntity createUser(UserEntity user) {
		return userRepository.save(user);
	}

	public UserEntity updateUser(Long id, UserEntity user) {
		UserEntity userData = userRepository.findById(id).orElseThrow();
		userData.setName(user.getName());
		userData.setDept(user.getDept());
		userData.setCollegename(user.getCollegename());
		return userRepository.save(userData);
	}

	public void deleteUser(Long id) {
		UserEntity userData = userRepository.findById(id).orElseThrow();
		userRepository.delete(userData);
	}

}
