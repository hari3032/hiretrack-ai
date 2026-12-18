package com.hari.hiretrack.repository;

import com.hari.hiretrack.entity.JobApplication;
import com.hari.hiretrack.entity.Stage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    Page<JobApplication> findByCandidateEmail(String candidateEmail, Pageable pageable);
    List<JobApplication> findByCandidateEmailOrderByUpdatedAtDesc(String candidateEmail);
    long countByCandidateEmailAndStage(String candidateEmail, Stage stage);
    long countByCandidateEmail(String candidateEmail);
}

