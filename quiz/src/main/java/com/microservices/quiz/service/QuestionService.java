package com.microservices.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservices.quiz.model.Question;
import com.microservices.quiz.repo.QuestionRepo;

@Service
public class QuestionService {

  @Autowired
  QuestionRepo repo;
  
  public List<Question> getAllQuestion() {
    return repo.findAll();
  }
}
