package com.example.Quiz.model;

import jakarta.persistence.*;

@Entity
@Table(name="start_quiz")
public class quiz_model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int user_id;
    int quiz_id;
    String name;
    long  mobile_no;
    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getQuiz_id() {
        return quiz_id;
    }

    public void setQuiz_id(int quiz_id) {
        this.quiz_id = quiz_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(long mobile_no) {
        this.mobile_no = mobile_no;
    }
}
