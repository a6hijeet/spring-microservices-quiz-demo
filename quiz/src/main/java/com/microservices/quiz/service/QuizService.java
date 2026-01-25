package com.microservices.quiz.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.microservices.quiz.model.Question;
import com.microservices.quiz.model.QuestionWrapper;
import com.microservices.quiz.model.Quiz;
import com.microservices.quiz.repo.QuestionRepo;
import com.microservices.quiz.repo.QuizRepo;

@Service
public class QuizService {

  @Autowired
  QuizRepo quizRepo;

  @Autowired
  QuestionRepo questionRepo;

  public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
    List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ);
    Quiz quiz = new Quiz();
    quiz.setTitle(title);
    quiz.setQuestions(questions);
    quizRepo.save(quiz);
    return ResponseEntity.status(HttpStatus.CREATED).body("Success");
  }

  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
    Optional<Quiz> quiz = quizRepo.findById(id);
    List<Question> questions = quiz.get().getQuestions();
    List<QuestionWrapper> questionWrappers = questions.stream().map(q -> 
                        new QuestionWrapper(
                          q.getId(),
                          q.getQuestionTitle(),
                          q.getOption1(),
                          q.getOption2(),
                          q.getOption3(),
                          q.getOption4())
                        ).toList();
    
    return ResponseEntity.ok(questionWrappers);   
  }
}
