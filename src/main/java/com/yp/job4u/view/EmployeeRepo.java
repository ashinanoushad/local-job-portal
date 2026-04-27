package com.yp.job4u.view;

import com.yp.job4u.model.Employee;
import com.yp.job4u.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "employees", path = "employee")
public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    public User findByUsername(String username);
}
