package com.example.Quiz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jdk.jfr.Enabled;

@Entity
@Table(name="question")
public class question_model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int Question_id;
   private  String question;
   private  String answerA;
   private  String answerB;
   private String answerC;
   private String answerD;

    private String finalanswer;

    public int getQuestion_id() {
        return Question_id;
    }

    public void setQuestion_id(int question_id) {
        Question_id = question_id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswerA() {
        return answerA;
    }

    public void setAnswerA(String answerA) {
        this.answerA = answerA;
    }

    public String getAnswerB() {
        return answerB;
    }

    public void setAnswerB(String answerB) {
        this.answerB = answerB;
    }

    public String getAnswerC() {
        return answerC;
    }

    public void setAnswerC(String answerC) {
        this.answerC = answerC;
    }

    public String getAnswerD() {
        return answerD;
    }

    public void setAnswerD(String answerD) {
        this.answerD = answerD;
    }

    public String getFinalanswer() {
        return finalanswer;
    }

    public void setFinalanswer(String finalAnswer) {
        this.finalanswer = finalAnswer;
    }
}
