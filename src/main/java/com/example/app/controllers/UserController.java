package com.example.app.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.app.entites.User;
import com.example.app.records.UserRecord;
import com.example.app.services.UserService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping(value = "/users")
public class UserController {

	@Autowired
	private UserService userService;

	@Operation(description = "Find all users by id")
	@GetMapping
	public ResponseEntity<List<User>> findAll() {
		return ResponseEntity.ok().body(userService.findAll());
	}

	@Operation(description = "Find user by id")
	@GetMapping(value = "/{id}")
	public ResponseEntity<User> findById(@PathVariable Long id) {
		return ResponseEntity.ok().body(userService.findById(id));
	}

	@Operation(description = "Create user")
	@PostMapping
	public ResponseEntity<User> insert(@RequestBody UserRecord userRecord) {
		userService.save(userRecord);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
		return ResponseEntity.created(uri).build();
	}
	
	@Operation(description = "Update User")
	@PutMapping(value = "/{id}")
	public ResponseEntity<User> update(@PathVariable Long id, @RequestBody UserRecord userRecord){
		User user = userService.update(id, userRecord);
		return ResponseEntity.ok().body(user);
	}

	@Operation(description = "Delete user by id")
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<Void> insert(@PathVariable Long id) {
		userService.delete(id);
		return ResponseEntity.noContent().build();

	}
}
