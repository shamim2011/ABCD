package com.example.demo.service;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.JobDto;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    @Autowired
    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public Job saveJob(JobDto jobDto, User employer) {
        Job job = new Job();
        job.setTitle(jobDto.getTitle());
        job.setDescription(jobDto.getDescription());
        job.setLocation(jobDto.getLocation());
        job.setCategory(jobDto.getCategory());
        job.setEmploymentType(jobDto.getEmploymentType());
        job.setSalary(jobDto.getSalary());
        job.setPostedDate(LocalDate.now());
        job.setExpiryDate(jobDto.getExpiryDate());
        job.setActive(true);
        job.setEmployer(employer);
        
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllActiveJobs() {
        return jobRepository.findByActiveTrue();
    }

    @Override
    public List<Job> getEmployerJobs(User employer) {
        return jobRepository.findByEmployer(employer);
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        return jobRepository.searchJobs(keyword);
    }

    @Override
    public List<Job> filterJobs(String category, String location, String employmentType) {
        return jobRepository.filterJobs(category, location, employmentType);
    }

    @Override
    public void deleteJob(Long id) {
        Job job = getJobById(id);
        job.setActive(false);
        jobRepository.save(job);
    }
}