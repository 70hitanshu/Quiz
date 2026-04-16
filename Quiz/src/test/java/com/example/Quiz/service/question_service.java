package com.example.Quiz.service;

import com.example.Quiz.model.dto_submit_answer;
import com.example.Quiz.model.question_model;
import com.example.Quiz.model.result_model;
import com.example.Quiz.repository.question_repo;
import com.example.Quiz.repository.result_repo;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import com.mysql.cj.x.protobuf.MysqlxExpr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Service
public class question_service {
    @Autowired
    question_repo question_repo;
    @Autowired
    result_repo resulat_repo;
    static int count=0;

    public String addQuestion(List<question_model> question_model) {
        question_repo.saveAll(question_model);
        return "save";
    }

    public Object getQuestion(int quizid) {
        HashSet<Integer> set=new HashSet<>();
        System.out.println(count);
        if(count==6){
            count=0;
            System.out.println(set);
            set.clear();
            return showResult(quizid);
        }

        question_model question=question_repo.getRandomQuestion();
        int check=question.getQuestion_id();
         set.add(check);
        count++;
         if(set.contains(check)) {
            question_model second_add = question_repo.getRandomQuestion();
            set.add(second_add.getQuestion_id());
            System.out.println("hii");

            return second_add;
        }
        else {

             set.add(check);
             return question;
         }


    }
        public result_model showResult ( int quizi){
        return resulat_repo.show(quizi);
    }

    public void submitAnswer(dto_submit_answer dto_submit) {
        question_model final_answer=question_repo.findById(dto_submit.getQuestion_id()).orElseThrow(() -> new RuntimeException("question is not present"));
        result_model  correct=resulat_repo.findById(dto_submit.getQuiz_is()).orElseThrow(() -> new RuntimeException("not present"));;
        result_model wrong=resulat_repo.findById(dto_submit.getQuiz_is()).orElseThrow(() -> new RuntimeException("not present"));
        if(final_answer.getFinalanswer().equals(dto_submit.getAnswer())){
          resulat_repo.setCorrect(dto_submit.getQuiz_is(),correct.getCorrect()+1);
        }
        else{
            resulat_repo.setWrong(dto_submit.getQuiz_is(),wrong.getWrong()+1);
        }
    }
}

