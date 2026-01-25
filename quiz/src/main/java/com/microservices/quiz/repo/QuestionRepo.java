package com.microservices.quiz.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.microservices.quiz.model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer>{

  List<Question> findByCategory(String category);

  @Query("SELECT q FROM Question q WHERE q.category = :category ORDER BY function('RAND') LIMIT :numQ")
  List<Question> findRandomQuestionsByCategory(String category, int numQ);

}
