package com.crud.Repositary;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.Entity.Users;

public interface UserRepo extends JpaRepository<Users, UUID> {

}
