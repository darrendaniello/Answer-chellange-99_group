package com.exercise.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exercise.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    
}