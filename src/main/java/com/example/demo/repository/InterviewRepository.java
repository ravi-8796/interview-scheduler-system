package com.example.demo.repository;

import com.example.demo.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InterviewRepository extends JpaRepository<Interview, Long> {

    List<Interview> findByStatus(String status);

    List<Interview> findByInterviewerName(String interviewerName);
    List<Interview> findByInterviewDate(String interviewDate);
}