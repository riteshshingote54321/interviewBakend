package com.crud.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.Entity.Users;
import com.crud.Service.userService;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*") 
public class UserController {

	@Autowired
	private userService service;

	
	@PostMapping
	public ResponseEntity<Users> createUser(@RequestBody Users users) {
		Users user = service.createUser(users);
		return new ResponseEntity<>(user, HttpStatus.CREATED);
	}

	
	@GetMapping
	public ResponseEntity<List<Users>> getAllUsers() {
		List<Users> all = service.getAllUser();
		return new ResponseEntity<>(all, HttpStatus.OK);
	}

	
	@GetMapping("/{id}")
	public ResponseEntity<Users> getUser(@PathVariable UUID id) {
		Users user = service.getUser(id);
		return new ResponseEntity<>(user, HttpStatus.OK);
	}

	// UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<Users> updateUser(@RequestBody Users users, @PathVariable UUID id) {
		Users updated = service.updateUsers(users, id);
		return new ResponseEntity<>(updated, HttpStatus.OK);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable UUID id) {
		service.delete(id);
		return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
	}
}