package com.example.demo.dto;



import javax.validation.constraints.NotBlank;

public class ApplicationDto {
    private Long id;
    private Long jobId;
    
    @NotBlank(message = "Cover letter is required")
    private String coverLetter;

    // Constructors
    public ApplicationDto() {
    }

    public ApplicationDto(Long jobId, String coverLetter) {
        this.jobId = jobId;
        this.coverLetter = coverLetter;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
}