package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Candidate name is required")
    private String candidateName;

    @NotBlank(message = "Interviewer name is required")
    private String interviewerName;

    @NotBlank(message = "Interview date is required")
    private String interviewDate;

    @NotBlank(message = "Interview time is required")
    private String interviewTime;

    @NotBlank(message = "Status is required")
    private String status;


    public Interview() {
    }


    public Long getId() {
        return id;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public String getInterviewerName() {
        return interviewerName;
    }

    public String getInterviewDate() {
        return interviewDate;
    }

    public String getInterviewTime() {
        return interviewTime;
    }

    public String getStatus() {
        return status;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public void setInterviewerName(String interviewerName) {
        this.interviewerName = interviewerName;
    }

    public void setInterviewDate(String interviewDate) {
        this.interviewDate = interviewDate;
    }

    public void setInterviewTime(String interviewTime) {
        this.interviewTime = interviewTime;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}