package com.crud.ServiceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.Entity.Users;
import com.crud.Repositary.UserRepo;
import com.crud.Service.userService;

@Service
public class UserServiceImpl implements userService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public Users createUser(Users users) {

        users.setCreatedAt(LocalDateTime.now());
        users.setUpdatedAt(LocalDateTime.now());

        return userRepo.save(users);
    }

    @Override
    public List<Users> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public Users getUser(UUID id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    @Override
    public Users updateUsers(Users users, UUID id) {

        Users existing = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existing.setTitle(users.getTitle());
        existing.setDescription(users.getDescription());
        existing.setCompleted(users.isCompleted());
        existing.setDueDate(users.getDueDate());
        existing.setUpdatedAt(LocalDateTime.now());

        return userRepo.save(existing);
    }

    @Override
    public void delete(UUID id) {

        Users existing = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        userRepo.delete(existing);
    }
}