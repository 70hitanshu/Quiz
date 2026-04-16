package com.example.Quiz.controller;

import com.example.Quiz.model.question_model;
import com.example.Quiz.service.question_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/question")
public class question_controller {
    @Autowired
    question_service question_service;

    @PostMapping("/addQuestion")
    public String addQuestion(@RequestBody List<question_model> model){
        return question_service.addQuestion(model);
    }
}
