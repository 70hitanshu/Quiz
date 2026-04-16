package com.example.Quiz.model;

import jakarta.persistence.*;

@Entity
@Table(name="result")
public class result_model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int correct;
    int wrong;
    @JoinColumn(name="quizid" ,referencedColumnName = "quiz_id")
    int quizid;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCorrect() {
        return correct;
    }

    public void setCorrect(int correct) {
        this.correct = correct;
    }

    public int getWrong() {
        return wrong;
    }

    public void setWrong(int wrong) {
        this.wrong = wrong;
    }

    public int getQuizid() {
        return quizid;
    }

    public void setQuizid(int quizid) {
        this.quizid = quizid;
    }
}
