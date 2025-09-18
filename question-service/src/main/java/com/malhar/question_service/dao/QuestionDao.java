package com.malhar.question_service.dao;

import com.malhar.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    @Query(value=" select q.id from questionList q where q.category=:category order by rand() limit :numQ ", nativeQuery=true)
    List<Integer> findRandomQuestions(String category, int numQ);
}
