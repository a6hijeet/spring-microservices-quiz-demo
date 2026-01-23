package com.microservices.quiz.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservices.quiz.model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer>{

}
