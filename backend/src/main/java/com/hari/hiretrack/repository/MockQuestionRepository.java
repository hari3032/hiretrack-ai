package com.hari.hiretrack.repository;

import com.hari.hiretrack.entity.MockQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MockQuestionRepository extends JpaRepository<MockQuestion, Long> {
    List<MockQuestion> findByCategory(String category);
}

