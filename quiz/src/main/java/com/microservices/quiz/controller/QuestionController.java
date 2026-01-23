package com.microservices.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.quiz.model.Question;
import com.microservices.quiz.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {

  @Autowired
  QuestionService service;
  
  @GetMapping("/all")
  public List<Question>  getAllQuestions() {
    return service.getAllQuestion();
  }
}
