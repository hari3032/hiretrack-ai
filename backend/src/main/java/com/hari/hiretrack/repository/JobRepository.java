package com.hari.hiretrack.repository;

import com.hari.hiretrack.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface JobRepository extends JpaRepository<Job, Long> {
    @Query("SELECT j FROM Job j WHERE (:q IS NULL OR LOWER(j.company) LIKE LOWER(CONCAT('%',:q,'%')) " +
           "OR LOWER(j.title) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(j.skillsRequired) LIKE LOWER(CONCAT('%',:q,'%'))) " +
           "AND (:location IS NULL OR j.location = :location)")
    Page<Job> search(@Param("q") String q, @Param("location") String location, Pageable pageable);
    List<Job> findTop5ByOrderByDeadlineAsc();
    long countByLocation(String location);
}

