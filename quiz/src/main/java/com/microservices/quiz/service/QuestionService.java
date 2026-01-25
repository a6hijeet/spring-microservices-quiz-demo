package com.microservices.quiz.service;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.microservices.quiz.exception.QuestionNotFoundException;
import com.microservices.quiz.model.Question;
import com.microservices.quiz.repo.QuestionRepo;

@Service
public class QuestionService {

  @Autowired
  QuestionRepo repo;
  
  public ResponseEntity<List<Question>> getAllQuestion() {
    try {
      return ResponseEntity
              .ok(repo.findAll());
    }
    catch(Exception e) {
      return ResponseEntity
              .status(HttpStatus.INTERNAL_SERVER_ERROR)
              .body(Collections.emptyList());
    }
  }

  public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
    try {
      return ResponseEntity
              .ok(repo.findByCategory(category));
    }
    catch(Exception e) {
      return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(Collections.emptyList());
    }
  }

  public ResponseEntity<Question> getQuestionById(int id) {
    try {
      Question question = repo.findById(id)
                              .orElseThrow(
                                () -> new QuestionNotFoundException(id)
                              );
      return ResponseEntity
              .ok(question);
    }
    catch (QuestionNotFoundException e) {
      throw e;
    }
    catch(Exception e) {
      return ResponseEntity
              .status(HttpStatus.INTERNAL_SERVER_ERROR)
              .build();
    }
  }

  public ResponseEntity<String> addQuestion(Question question) {
    try {
      repo.save(question);
      return ResponseEntity
              .status(HttpStatus.CREATED)
              .body("Success");
    }
    catch(Exception e) {
      return ResponseEntity
              .status(HttpStatus.INTERNAL_SERVER_ERROR)
              .body("Failed to add question");
    }
  }

  public ResponseEntity<String> updateQuestion(Question question) {
    try {
      int id = question.getId();
      repo.findById(id)
                        .orElseThrow(
                          () -> new QuestionNotFoundException(id)
                        );
      repo.save(question);
      return ResponseEntity
              .ok("Success");
    }
    catch(QuestionNotFoundException e) {
      throw e;
    }
    catch (Exception e) {
      return ResponseEntity
              .status(HttpStatus.INTERNAL_SERVER_ERROR)
              .body("Failed to update question");
    }
  }
  
  public ResponseEntity<String> deleteQuestion(int id) {
    try {
      Question q = repo.findById(id)
                       .orElseThrow(
                          () -> new QuestionNotFoundException(id)
                        );
      repo.delete(q);
      return ResponseEntity
              .ok("Success");
    }
    catch (QuestionNotFoundException e) {
      throw e;
    }
    catch (Exception e) {
      return ResponseEntity
              .status(HttpStatus.INTERNAL_SERVER_ERROR)
              .body("Failed to delete");
    }
  }
}
