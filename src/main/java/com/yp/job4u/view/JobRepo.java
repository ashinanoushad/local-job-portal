package com.yp.job4u.view;

import com.yp.job4u.model.Employer;
import com.yp.job4u.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepo extends JpaRepository<Job, Long> {

    public List<Job> findByEmployer(Employer employer);

}
