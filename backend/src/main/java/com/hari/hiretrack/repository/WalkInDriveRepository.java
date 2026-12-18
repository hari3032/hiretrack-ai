package com.hari.hiretrack.repository;

import com.hari.hiretrack.entity.WalkInDrive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface WalkInDriveRepository extends JpaRepository<WalkInDrive, Long> {
    Page<WalkInDrive> findByCity(String city, Pageable pageable);
    List<WalkInDrive> findByDriveDateGreaterThanEqualOrderByDriveDateAsc(LocalDate date);
}

