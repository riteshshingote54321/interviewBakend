package com.crud.Service;

import java.util.List;
import java.util.UUID;

import com.crud.Entity.Users;

public interface userService {
	
	Users createUser(Users users);
	List<Users> getAllUser();
	void delete(UUID Id);
	Users getUser(UUID id);
	Users updateUsers(Users users , UUID id);

	
}
