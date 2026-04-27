package com.yp.job4u.view;

import com.yp.job4u.model.Employee;
import com.yp.job4u.model.Job;
import com.yp.job4u.model.JobAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobAssignmentRepo extends JpaRepository<JobAssignment, Long>  {

    public List<JobAssignment> findByJob(Job job);

    public List<JobAssignment> findByEmployeeAndJob(Employee employee, Job job);
}
