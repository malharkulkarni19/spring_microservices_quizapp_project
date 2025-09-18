package com.malhar.quizapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.malhar.quizapp.model.Question;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    @Query(value=" select * from questionList q where q.category=:category order by rand() limit :numQ ", nativeQuery=true)
    List<Question> findRandomQuestions(String category, int numQ);
}
