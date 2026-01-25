package com.microservices.quiz.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.quiz.model.Question;
import com.microservices.quiz.model.QuestionWrapper;
import com.microservices.quiz.service.QuizService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("quiz")
public class QuizController {

  @Autowired
  QuizService service;
  
  @PostMapping("create")
  public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {
      System.out.println(category + " " + numQ + " " + title );
      return service.createQuiz(category, numQ, title);
  }

  @GetMapping("get/{id}")
  public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id) {
      return service.getQuizQuestions(id);
  }
  
  
}
