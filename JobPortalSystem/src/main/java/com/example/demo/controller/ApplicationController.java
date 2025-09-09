package com.example.demo.controller;


import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.ApplicationDto;
import com.example.demo.entity.Application;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.service.ApplicationService;
import com.example.demo.service.JobService;
import com.example.demo.service.UserService;

@Controller
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final UserService userService;
    private final JobService jobService;

    @Autowired
    public ApplicationController(ApplicationService applicationService, 
                                UserService userService, 
                                JobService jobService) {
        this.applicationService = applicationService;
        this.userService = userService;
        this.jobService = jobService;
    }

    @GetMapping("/applicant")
    public String userApplications(Model model) {
        User applicant = userService.getCurrentUser();
        List<Application> applications = applicationService.getUserApplications(applicant);
        model.addAttribute("applications", applications);
        return "applications/applicant-list";
    }

    @GetMapping("/employer/{jobId}")
    public String jobApplications(@PathVariable Long jobId, Model model) {
        Job job = jobService.getJobById(jobId);
        List<Application> applications = applicationService.getJobApplications(job);
        model.addAttribute("applications", applications);
        model.addAttribute("job", job);
        return "applications/employer-list";
    }

    @GetMapping("/apply/{jobId}")
    public String showApplicationForm(@PathVariable Long jobId, Model model) {
        User applicant = userService.getCurrentUser();
        Job job = jobService.getJobById(jobId);
        
        if (applicationService.hasUserAppliedToJob(applicant, job)) {
            return "redirect:/jobs/" + jobId + "?applied";
        }
        
        ApplicationDto applicationDto = new ApplicationDto();
        applicationDto.setJobId(jobId);
        model.addAttribute("application", applicationDto);
        model.addAttribute("job", job);
        return "applications/apply";
    }

    @PostMapping("/apply")
    public String applyToJob(@ModelAttribute("application") @Valid ApplicationDto applicationDto, 
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            Job job = jobService.getJobById(applicationDto.getJobId());
            model.addAttribute("job", job);
            return "applications/apply";
        }
        
        User applicant = userService.getCurrentUser();
        Job job = jobService.getJobById(applicationDto.getJobId());
        applicationService.applyToJob(applicationDto, applicant, job);
        
        return "redirect:/applications/applicant?success";
    }

    @PostMapping("/employer/update-status/{id}")
    public String updateApplicationStatus(@PathVariable Long id, 
                                         @RequestParam String status) {
        applicationService.updateApplicationStatus(id, status);
        Application application = applicationService.getApplicationById(id);
        return "redirect:/applications/employer/" + application.getJob().getId() + "?updated";
    }
}