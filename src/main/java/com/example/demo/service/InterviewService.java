package com.example.demo.service;

import com.example.demo.model.Interview;
import com.example.demo.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview saveInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    public Interview getInterviewById(Long id) {
        return interviewRepository.findById(id).orElse(null);
    }

    public Interview updateInterview(Long id, Interview interview) {
        interview.setId(id);
        return interviewRepository.save(interview);
    }

    public void deleteInterview(Long id) {
        interviewRepository.deleteById(id);
    }

    public List<Interview> getInterviewsByStatus(String status) {
        return interviewRepository.findByStatus(status);
    }

    public List<Interview> getInterviewsByInterviewerName(String interviewerName) {
        return interviewRepository.findByInterviewerName(interviewerName);
    }

    public List<Interview> getInterviewsByDate(String interviewDate) {
        return interviewRepository.findByInterviewDate(interviewDate);
    }
}