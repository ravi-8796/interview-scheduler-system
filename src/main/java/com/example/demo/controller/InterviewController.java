package com.example.demo.controller;

import com.example.demo.model.Interview;
import com.example.demo.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @PostMapping
    public Interview addInterview(@RequestBody Interview interview) {
        return interviewService.saveInterview(interview);
    }

    @GetMapping("/{id}")
    public Interview getInterviewById(@PathVariable Long id) {
        return interviewService.getInterviewById(id);
    }

    @PutMapping("/{id}")
    public Interview updateInterview(@PathVariable Long id,
                                     @RequestBody Interview interview) {
        return interviewService.updateInterview(id, interview);
    }

    @DeleteMapping("/{id}")
    public void deleteInterview(@PathVariable Long id) {
        interviewService.deleteInterview(id);
    }

    @GetMapping("/status/{status}")
    public List<Interview> getInterviewsByStatus(@PathVariable String status) {
        return interviewService.getInterviewsByStatus(status);
    }

    @GetMapping("/interviewer/{interviewerName}")
    public List<Interview> getInterviewsByInterviewerName(@PathVariable String interviewerName) {
        return interviewService.getInterviewsByInterviewerName(interviewerName);
    }

    @GetMapping("/date/{interviewDate}")
    public List<Interview> getInterviewsByDate(@PathVariable String interviewDate) {
        return interviewService.getInterviewsByDate(interviewDate);
    }
}