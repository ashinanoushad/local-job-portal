package com.yp.job4u.controller;

import com.yp.job4u.model.*;
import com.yp.job4u.view.EmployeeRepo;
import com.yp.job4u.view.EmployerRepo;
import com.yp.job4u.view.RatingRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;

import com.yp.job4u.view.UserRepo;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RatingRepo ratingRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private EmployerRepo employerRepo;

    SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();

    @GetMapping("")
    public String viewHomePage() {
        return "index";
    }

    @GetMapping("/login")
    String login() {
        return "login";
    }

    @GetMapping("/logout")
    String logout(Authentication authentication, HttpServletRequest request, HttpServletResponse response) {
        this.logoutHandler.logout(request, response, authentication);
        return "redirect:/login?logout";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "signup_form";
    }

    @PostMapping("/process_register")
    public String processRegister(User user) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        if (user.getUserType().equalsIgnoreCase("employee")) {
            employeeRepo.save(new Employee(user));
        }
        else if (user.getUserType().equalsIgnoreCase("employer")) {
            employerRepo.save(new Employer(user));
        }
        else
            userRepo.save(user);

        return "redirect:/login?success";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String loggedInUserName = loggedInUser.getUsername();
        model.addAttribute("userName", loggedInUserName);
        List<User> listUsers = userRepo.findAll();

        for(User user: listUsers) {
            RatingId ratingId = new RatingId(user, loggedInUser);
            Rating userRating = ratingRepo.findById(ratingId).orElse(null);
            user.setUserRating(userRating != null ? userRating.getValue() : 0);
        }

        model.addAttribute("listUsers", listUsers);

        return "users";
    }

    @DeleteMapping("/users/{id}")
    public String remove(@PathVariable("id") Long id) {
        userRepo.deleteById(id);
        return "redirect:/users";
    }

}
