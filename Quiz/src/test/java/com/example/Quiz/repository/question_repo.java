package com.example.Quiz.repository;

import com.example.Quiz.model.question_model;
import com.example.Quiz.model.quiz_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface question_repo  extends JpaRepository<question_model,Integer> {
    @Query(value = "SELECT  * FROM question ORDER BY RAND() LIMIT 1", nativeQuery = true)
    question_model getRandomQuestion();
}
