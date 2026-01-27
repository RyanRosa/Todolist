package com.example.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.app.entites.User;
import com.example.app.records.UserRecord;
import com.example.app.repositories.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	public List<User> findAll() {
		return userRepository.findAll();
	}

	public User findById(Long id) {
		return userRepository.findById(id).get();
	}

	public User save(UserRecord userRecord) {
		return userRepository.save(new User(userRecord));
	}

	public void delete(Long id) {
		userRepository.deleteById(id);
	}

	public User update(Long id, UserRecord user) {
		User update = userRepository.getReferenceById(id);
		updateData(user, update);
		return userRepository.save(update);
		
	}
	
	private void updateData(UserRecord userRecord, User update) {
		update.setName(userRecord.name());
		update.setNickname(userRecord.nickname());
	}
}
