package com.yp.job4u.controller;

import com.yp.job4u.model.*;
import com.yp.job4u.view.JobAssignmentRepo;
import com.yp.job4u.view.JobRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JobAssignmentController {

    @Autowired
    private JobAssignmentRepo jobAssignmentRepo;

    @Autowired
    private JobRepo jobRepo;

    @GetMapping("/jobs/{id}/apply")
    public String showJobApplicationForm(Model model, @PathVariable("id") Long id) {

        Job job = jobRepo.findById(id).orElse(null);

        if(job.getIsAssigned() != null ? job.getIsAssigned() : false) {
            return "redirect:/jobs/" + id + "?errClosed";
        }

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employee"))) {
            List<JobAssignment> employeeApplications = jobAssignmentRepo.findByEmployeeAndJob((Employee) loggedInUser, job);
            if (!employeeApplications.isEmpty()) {
                return "redirect:/jobs/" + id + "?errDup";
            }
        } else {
            return "redirect:/jobs/" + id + "?errAuth";
        }

        model.addAttribute("currencyValues", Currency.values());
        model.addAttribute("job", job);
        model.addAttribute("jobApplication", new JobAssignment());

        return "jobApplication_form";
    }

    @PostMapping("/jobs/{id}/apply")
    public String processCreateJobApplication(JobAssignment jobApplication, @PathVariable("id") Long id) {
        Job job = jobRepo.findById(id).orElse(null);
        jobApplication.setJob(job);

        if(job.getIsAssigned() != null ? job.getIsAssigned() : false) {
            return "redirect:/jobs/" + id + "?errClosed";
        }

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employee"))) {
            List<JobAssignment> employeeApplications = jobAssignmentRepo.findByEmployeeAndJob((Employee) loggedInUser, job);
            if(!employeeApplications.isEmpty()) {
                return "redirect:/jobs/" + id + "?errDup";
            }
            jobApplication.setEmployee((Employee) loggedInUser);
        }

        jobAssignmentRepo.save(jobApplication);
        return "redirect:/jobs/" + id + "?success";
    }

    @GetMapping("/jobs/{jobId}/applications/{applicationId}")
    public String showJobApplicationEditForm(Model model,
                 @PathVariable("jobId") Long jobId,
                 @PathVariable("applicationId") Long applicationId) {

        Job job = jobRepo.findById(jobId).orElse(null);
        JobAssignment jobApplication = jobAssignmentRepo.findById(applicationId).orElse(null);
        JobAssignment existingJobApplication = jobAssignmentRepo.findById(applicationId).orElse(null);
        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(job == null)
            return "redirect:/jobs?nonExist";

        if(existingJobApplication == null)
            return "redirect:/jobs/" + jobId + "?nonExist";

        if(existingJobApplication.getEmployee().getId() != loggedInUser.getId())
            return  "redirect:/jobs/" + jobId + "?errAuth";

        if(job.getIsAssigned() != null ? job.getIsAssigned() : false) {
            return "redirect:/jobs/" + jobId + "?errClosed";
        }

        model.addAttribute("currencyValues", Currency.values());
        model.addAttribute("job", job);
        model.addAttribute("jobApplication", jobApplication);

        return "jobApplication_form";
    }

    @PostMapping("/jobs/{jobId}/applications/{applicationId}")
    public String processUpdateJobApplication(JobAssignment jobApplication,
                                             @PathVariable("jobId") Long jobId,
                                             @PathVariable("applicationId") Long applicationId) {

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Job job = jobRepo.findById(jobId).orElse(null);
        JobAssignment existingJobApplication = jobAssignmentRepo.findById(applicationId).orElse(null);
        jobApplication.setJob(job);

        if(loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employee")))
            jobApplication.setEmployee((Employee) loggedInUser);

        if(job == null)
            return "redirect:/jobs?nonExist";

        if(existingJobApplication == null)
            return "redirect:/jobs/" + jobId + "?nonExist";

        if(existingJobApplication.getEmployee().getId() != loggedInUser.getId())
            return  "redirect:/jobs/" + jobId + "?errAuth";

        if(job.getIsAssigned() != null ? job.getIsAssigned() : false) {
            return "redirect:/jobs/" + jobId + "?errClosed";
        }

        jobAssignmentRepo.save(jobApplication);
        return "redirect:/jobs/" + jobId;
    }

    @PostMapping("/jobs/{jobId}/applications/{applicationId}/accept")
    public String acceptJobApplication(@PathVariable("jobId") Long jobId,
                                       @PathVariable("applicationId") Long applicationId) {

        JobAssignment jobApplication = jobAssignmentRepo.findById(applicationId).orElse(null);
        Job job = jobRepo.findById(jobId).orElse(null);

        if(job == null)
            return "redirect:/jobs?nonExist";

        if(jobApplication == null)
            return "redirect:/jobs/" + jobId + "?nonExist";

        if(job.getIsAssigned() != null ? job.getIsAssigned() : false) {
            return "redirect:/jobs/" + jobId + "?errClosed";
        }

        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(loggedInUser.getAuthorities().contains(new SimpleGrantedAuthority("Employer"))) {
            if(loggedInUser.getId() != jobApplication.getJob().getEmployer().getId())
                return "redirect:/jobs?errAuth";
        } else
            return "redirect:/jobs?errAuth";

        if(jobApplication != null) {
            jobApplication.setAssigned(true);
            jobAssignmentRepo.save(jobApplication);
        }

        return "redirect:/jobs/" + jobId;
    }
}
