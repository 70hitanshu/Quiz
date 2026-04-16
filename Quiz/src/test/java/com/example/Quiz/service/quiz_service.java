package com.example.Quiz.service;

import com.example.Quiz.model.quiz_model;
import com.example.Quiz.repository.quiz_repository;
import com.example.Quiz.repository.result_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class quiz_service {
    @Autowired
    quiz_repository repo;
    @Autowired
    result_repo resul_repository;

    public String save(quiz_model model) {
        if(repo.existsById(model.getQuiz_id())){
            return "all ready exits";}
        repo.save(model);
        resul_repository.insertResult(0, model.getQuiz_id(), 0);
        return "Quiz saved";
    }
}
