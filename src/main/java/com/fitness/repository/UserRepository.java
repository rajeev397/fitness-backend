package com.fitness.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitness.model.User;

public interface UserRepository extends JpaRepository<User, String> {

    boolean existsByEmail(String email);
    
    Optional<User> findById(String userId);
    
    Optional<User> findByEmail(String email);
}