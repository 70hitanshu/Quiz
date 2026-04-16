package com.example.Quiz.repository;

import com.example.Quiz.model.result_model;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.beans.Transient;

public interface result_repo extends JpaRepository<result_model,Integer> {
      @Modifying
      @Transactional
    @Query(value = "insert into result(correct,quizid,wrong) values(?1,?2,?3)",nativeQuery = true)
    void insertResult( int correct,int quizid, int wrong);

      @Modifying
      @Transactional
    @Query(value="update result set correct=?2 where quizid=?1",nativeQuery = true )
    void setCorrect(int quizid,int correct);

    @Modifying
    @Transactional
    @Query(value="update result set wrong=?2 where quizid=?1",nativeQuery = true )
    void setWrong(int quizid,int wrong);

    @Query(value="select * from result where quizid=?1",nativeQuery = true)
    result_model show(int quisid);
}
