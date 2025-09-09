package com.example.demo.service;




import java.util.List;

import com.example.demo.dto.ApplicationDto;
import com.example.demo.entity.Application;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;

public interface ApplicationService {
    Application applyToJob(ApplicationDto applicationDto, User applicant, Job job);
    List<Application> getUserApplications(User applicant);
    List<Application> getJobApplications(Job job);
    Application getApplicationById(Long id);
    void updateApplicationStatus(Long id, String status);
    boolean hasUserAppliedToJob(User applicant, Job job);
}