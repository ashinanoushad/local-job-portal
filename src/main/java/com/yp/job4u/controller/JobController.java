package com.yp.job4u.controller;

import com.yp.job4u.model.*;
import com.yp.job4u.view.JobAssignmentRepo;
import com.yp.job4u.view.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobRepo jobRepo;

    @Autowired
    private JobAssignmentRepo jobAssignmentRepo;

    @GetMapping("/jobs")
    public String listJobs(Model model) {
        List<Job> jobList = jobRepo.findAll();

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employee"))) {
            for(Job job: jobList) {
                job.setIsAssignedToMe(false);
                List<JobAssignment> employeeApplications = jobAssignmentRepo.findByEmployeeAndJob((Employee) loggedInUser, job);
                for(JobAssignment application: employeeApplications) {
                    if(application.isAssigned()) {
                        job.setIsAssignedToMe(true);
                        break;
                    }
                }
            }
        }

        model.addAttribute("jobList", jobList);

        return "jobs";
    }

    @GetMapping("/jobs/create")
    public String showJobCreationForm(Model model) {

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employer"))) {
            return "redirect:/jobs?errAuth";
        }

        model.addAttribute("currencyValues", Currency.values());
        model.addAttribute("job", new Job());
        model.addAttribute("jobApplications", null);

        return "job_form";
    }

    @GetMapping("/jobs/{id}")
    public String showJobEditForm(Model model, @PathVariable("id") Long id) {

        model.addAttribute("currencyValues", Currency.values());

        Job job = jobRepo.findById(id).orElse(null);
        model.addAttribute("job", job);

        if(job == null)
            return "redirect:/jobs?nonExist";

        List<JobAssignment> jobApplications = null;
        JobAssignment employeeApplication = null;

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employer"))) {
            if (job.getEmployer().getId() != loggedInUser.getId())
                return "redirect:/jobs?errAuth";
        }


         if (loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employee"))) {
             List<JobAssignment> employeeApplications = jobAssignmentRepo.findByEmployeeAndJob((Employee) loggedInUser, job);
             if(!employeeApplications.isEmpty())
                employeeApplication = employeeApplications.get(0);
        } else {
             jobApplications = jobAssignmentRepo.findByJob(job);
         }

        model.addAttribute("jobApplications", jobApplications);
        model.addAttribute("employeeApplication", employeeApplication);

        return "job_form";
    }

    @PostMapping("/process_job")
    public String processCreateJob(Job job) {
        if(job.getEmployer() == null) {
            User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if(loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employer")))
                job.setEmployer((Employer) loggedInUser);
        }
        jobRepo.save(job);
        return "redirect:/jobs";
    }

    @DeleteMapping("/jobs/{id}")
    @PreAuthorize("hasAuthority('Admin')")
    public String deleteJob(@PathVariable("id") Long id) {
        jobRepo.deleteById(id);
        return "redirect:/jobs";
    }

}
