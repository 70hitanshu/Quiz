package com.example.Quiz.controller;

import com.example.Quiz.model.dto_submit_answer;
import com.example.Quiz.model.question_model;
import com.example.Quiz.model.quiz_model;
import com.example.Quiz.service.question_service;
import com.example.Quiz.service.quiz_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/quiz")
public class quiz_controller {
    @Autowired
    quiz_service service;
    @Autowired
    question_service question_service;
    @PostMapping("/add")
    public String save(@RequestBody quiz_model model){
        return service.save(model);
    }
    @GetMapping("/question/{quizid}")
    public Object getQuestion(@PathVariable int quizid){
        return question_service.getQuestion(quizid);
    }

    @PostMapping("/submitAnswer")
    public void submitAnswer(@RequestBody dto_submit_answer dto){
           question_service.submitAnswer(dto) ;
    }
}
