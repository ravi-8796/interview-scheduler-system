package com.example.demo.controller;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import com.example.demo.model.Candidate;
import com.example.demo.model.Interview;
import com.example.demo.service.CandidateService;
import com.example.demo.service.InterviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private InterviewService interviewService;


    // ================= HOME =================

    @GetMapping("/")
    public String home(Model model) {

        // Total Candidates
        int totalCandidates = candidateService.getAllCandidates().size();

        // Total Interviews
        var interviews = interviewService.getAllInterviews();

        int totalInterviews = interviews.size();

        // Scheduled Interviews
        long scheduled = interviews.stream()
                .filter(i -> "Scheduled".equalsIgnoreCase(i.getStatus()))
                .count();

        // Completed Interviews
        long completed = interviews.stream()
                .filter(i -> "Completed".equalsIgnoreCase(i.getStatus()))
                .count();

        model.addAttribute("totalCandidates", totalCandidates);
        model.addAttribute("totalInterviews", totalInterviews);
        model.addAttribute("scheduled", scheduled);
        model.addAttribute("completed", completed);

        return "index";
    }


    // ================= CANDIDATE =================

    // Add Candidate page
    @GetMapping("/candidate-form")
    public String candidateForm(Model model) {

        model.addAttribute("candidate", new Candidate());

        return "candidate-form";
    }

    // Save Candidate
    @PostMapping("/candidate/save")
    public String saveCandidate(
            @Valid @ModelAttribute Candidate candidate,
            BindingResult result) {

        if (result.hasErrors()) {
            return "candidate-form";
        }

        candidateService.saveCandidate(candidate);

        return "redirect:/candidates";
    }

    // View Candidates
    @GetMapping("/candidates")
    public String candidates(Model model) {

        model.addAttribute(
                "candidates",
                candidateService.getAllCandidates()
        );

        return "candidates";
    }
    // ================= EDIT CANDIDATE =================

    @GetMapping("/candidate/edit/{id}")
    public String editCandidate(@PathVariable Long id, Model model) {

        Candidate candidate = candidateService.getCandidateById(id);

        model.addAttribute("candidate", candidate);

        return "candidate-form";
    }


// ================= UPDATE CANDIDATE =================

    @PostMapping("/candidate/update/{id}")
    public String updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute Candidate candidate,
            BindingResult result) {

        if (result.hasErrors()) {
            candidate.setId(id);
            return "candidate-form";
        }

        candidateService.updateCandidate(id, candidate);

        return "redirect:/candidates";
    }


// ================= DELETE CANDIDATE =================

    @GetMapping("/candidate/delete/{id}")
    public String deleteCandidate(@PathVariable Long id) {

        candidateService.deleteCandidate(id);

        return "redirect:/candidates";
    }


    // ================= INTERVIEW =================

    // Add Interview page
    @GetMapping("/interview-form")
    public String interviewForm(Model model) {

        model.addAttribute("interview", new Interview());
        model.addAttribute("isEdit", false);

        return "interview-form";
    }
    // Save Interview
    @PostMapping("/interview/save")
    public String saveInterview(
            @Valid @ModelAttribute("interview") Interview interview,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "interview-form";
        }

        interviewService.saveInterview(interview);

        return "redirect:/interviews";
    }

    // View Interviews
    @GetMapping("/interviews")
    public String interviews(Model model) {

        model.addAttribute(
                "interviews",
                interviewService.getAllInterviews()
        );

        return "interviews";
    }


    // ================= EDIT INTERVIEW =================

    @GetMapping("/interview/edit/{id}")
    public String editInterview(
            @PathVariable Long id,
            Model model) {

        Interview interview =
                interviewService.getInterviewById(id);

        model.addAttribute("interview", interview);
        model.addAttribute("isEdit", true);

        return "interview-form";
    }


    // ================= UPDATE INTERVIEW =================

    @PostMapping("/interview/update/{id}")
    public String updateInterview(
            @PathVariable Long id,
            @Valid @ModelAttribute("interview") Interview interview,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            interview.setId(id);
            model.addAttribute("isEdit", true);
            return "interview-form";
        }

        interviewService.updateInterview(id, interview);

        return "redirect:/interviews";
    }


    // ================= DELETE INTERVIEW =================

    @GetMapping("/interview/delete/{id}")
    public String deleteInterview(
            @PathVariable Long id) {

        interviewService.deleteInterview(id);

        return "redirect:/interviews";
    }
}