package com.fitness.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fitness.model.Goal;

@Repository
public interface GoalRepository extends JpaRepository<Goal, String> {

    Optional<Goal> findByUserId(String userId);
    
    boolean existsByUserId(String userId);

}