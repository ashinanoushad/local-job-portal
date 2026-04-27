package com.yp.job4u.view;

import com.yp.job4u.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "users", path = "user")
public interface UserRepo extends JpaRepository<User, Long> {
    public User findByUsername(String username);
}
