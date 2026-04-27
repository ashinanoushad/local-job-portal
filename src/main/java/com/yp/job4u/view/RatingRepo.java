package com.yp.job4u.view;

import com.yp.job4u.model.Rating;
import com.yp.job4u.model.RatingId;
import com.yp.job4u.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface RatingRepo extends JpaRepository<Rating, RatingId>  {

    public List<Rating> findByForUser(User forUser);
}
