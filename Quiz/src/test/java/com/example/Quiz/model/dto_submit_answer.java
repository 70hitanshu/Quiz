package com.example.Quiz.model;

public class dto_submit_answer {
    int question_id;
    String answer;
    int quiz_is;

    public int getQuestion_id() {
        return question_id;
    }

    public void setQuestion_id(int question_id) {
        this.question_id = question_id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public int getQuiz_is() {
        return quiz_is;
    }

    public void setQuiz_is(int quiz_is) {
        this.quiz_is = quiz_is;
    }
}
