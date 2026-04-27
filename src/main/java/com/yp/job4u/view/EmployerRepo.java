package com.yp.job4u.view;

import com.yp.job4u.model.Employer;
import com.yp.job4u.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "employers", path = "employer")
public interface EmployerRepo extends JpaRepository<Employer, Long> {
    public User findByUsername(String username);
}
