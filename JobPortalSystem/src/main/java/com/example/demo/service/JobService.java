package com.example.demo.service;



import java.util.List;

import com.example.demo.dto.JobDto;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;

public interface JobService {
    Job saveJob(JobDto jobDto, User employer);
    List<Job> getAllActiveJobs();
    List<Job> getEmployerJobs(User employer);
    Job getJobById(Long id);
    List<Job> searchJobs(String keyword);
    List<Job> filterJobs(String category, String location, String employmentType);
    void deleteJob(Long id);
}