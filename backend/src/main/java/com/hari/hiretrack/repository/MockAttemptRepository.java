package com.hari.hiretrack.repository;

import com.hari.hiretrack.entity.MockAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MockAttemptRepository extends JpaRepository<MockAttempt, Long> {
    List<MockAttempt> findByCandidateEmailOrderByAttemptedAtDesc(String candidateEmail);
}

