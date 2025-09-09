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

import com.example.demo.dto.JobDto;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.service.JobService;
import com.example.demo.service.UserService;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final UserService userService;

    @Autowired
    public JobController(JobService jobService, UserService userService) {
        this.jobService = jobService;
        this.userService = userService;
    }

    @GetMapping
    public String listJobs(Model model) {
        List<Job> jobs = jobService.getAllActiveJobs();
        model.addAttribute("jobs", jobs);
        return "jobs/list";
    }

    @GetMapping("/search")
    public String searchJobs(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Job> jobs;
        if (keyword != null && !keyword.isEmpty()) {
            jobs = jobService.searchJobs(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            jobs = jobService.getAllActiveJobs();
        }
        model.addAttribute("jobs", jobs);
        return "jobs/list";
    }

    @GetMapping("/filter")
    public String filterJobs(@RequestParam(value = "category", required = false) String category,
                             @RequestParam(value = "location", required = false) String location,
                             @RequestParam(value = "employmentType", required = false) String employmentType,
                             Model model) {
        List<Job> jobs = jobService.filterJobs(category, location, employmentType);
        model.addAttribute("jobs", jobs);
        model.addAttribute("category", category);
        model.addAttribute("location", location);
        model.addAttribute("employmentType", employmentType);
        return "jobs/list";
    }

    @GetMapping("/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        model.addAttribute("job", job);
        return "jobs/view";
    }

    @GetMapping("/employer")
    public String employerJobs(Model model) {
        User employer = userService.getCurrentUser();
        List<Job> jobs = jobService.getEmployerJobs(employer);
        model.addAttribute("jobs", jobs);
        return "jobs/employer-list";
    }

    @GetMapping("/employer/new")
    public String showJobForm(Model model) {
        model.addAttribute("job", new JobDto());
        return "jobs/create";
    }

    @PostMapping("/employer/new")
    public String createJob(@ModelAttribute("job") @Valid JobDto jobDto, BindingResult result) {
        if (result.hasErrors()) {
            return "jobs/create";
        }
        
        User employer = userService.getCurrentUser();
        jobService.saveJob(jobDto, employer);
        return "redirect:/jobs/employer?success";
    }

    @PostMapping("/employer/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "redirect:/jobs/employer?deleted";
    }
}