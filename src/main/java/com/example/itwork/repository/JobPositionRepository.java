package com.example.itwork.repository;

import com.example.itwork.model.JobPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JobPositionRepository extends JpaRepository<JobPosition, Integer>, JpaSpecificationExecutor<JobPosition> {
}