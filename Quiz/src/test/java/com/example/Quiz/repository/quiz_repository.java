package com.example.Quiz.repository;

import com.example.Quiz.model.quiz_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface quiz_repository extends JpaRepository<quiz_model,Integer> {
}
