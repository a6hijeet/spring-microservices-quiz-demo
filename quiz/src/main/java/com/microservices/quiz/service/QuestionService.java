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

  public List<Question> getQuestionsByCategory(String category) {
    return repo.findByCategory(category);
  }

  public String addQuestion(Question question) {
    Question q = repo.save(question);
    if(q == null)
        return "Failed";
    return "Success";
  }

  public String updateQuestion(Question question) {
    Question q = repo.save(question);
    if(q == null)
        return "Failed";
    return "Success";
  }
  
  public void deleteQuestion(int id) {
    repo.deleteById(id);
  }
}
