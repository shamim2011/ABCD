package com.example.demo.service;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ApplicationDto;
import com.example.demo.entity.Application;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    @Autowired
    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    public Application applyToJob(ApplicationDto applicationDto, User applicant, Job job) {
        Application application = new Application();
        application.setApplicationDate(LocalDate.now());
        application.setStatus("PENDING");
        application.setApplicant(applicant);
        application.setJob(job);
        application.setCoverLetter(applicationDto.getCoverLetter());
        
        return applicationRepository.save(application);
    }

    @Override
    public List<Application> getUserApplications(User applicant) {
        return applicationRepository.findByApplicant(applicant);
    }

    @Override
    public List<Application> getJobApplications(Job job) {
        return applicationRepository.findByJob(job);
    }

    @Override
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
    }

    @Override
    public void updateApplicationStatus(Long id, String status) {
        Application application = getApplicationById(id);
        application.setStatus(status);
        applicationRepository.save(application);
    }

    @Override
    public boolean hasUserAppliedToJob(User applicant, Job job) {
        return applicationRepository.findByApplicantAndJob(applicant, job).isPresent();
    }
}
