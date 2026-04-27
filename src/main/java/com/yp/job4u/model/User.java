package com.yp.job4u.model;

import com.yp.job4u.view.RatingRepo;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Formula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Entity
@Data
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String username;

    private String password;

    private String email;

    private String firstName;

    private String lastName;

    private String userType;

    @OneToMany(mappedBy = "forUser", fetch = FetchType.EAGER)
    private Set<Rating> ratings;

    @Formula(value="(SELECT AVG(r.VALUE) FROM rating r WHERE r.for_user_id = id)")
    private Double avgRating;

    @Transient
    private Double userRating;

    @Override
    public Collection<GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(this.userType));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
