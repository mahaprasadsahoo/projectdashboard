package com.projectdashboard.dashboard.controllers;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@Controller
@RequestMapping("/api")
public class HomeController {
	
	 @PreAuthorize("hasRole('MODERATOR')")
	 @GetMapping("/home")
	    public String showDashboard() {
	        // This method will be invoked when a GET request is made to /dashboard
	        // and the user is authenticated.
	        return "home"; // This refers to a Thymeleaf, JSP, or other template file named dashboard.html (or .jsp, etc.)
	    }

	    // You can add more methods to handle specific dashboard functionalities
	    // For example, displaying user profile, settings, etc.
	    @PreAuthorize("hasRole('MODERATOR')")
	    @GetMapping("/home/profile")
	    public String showProfile() {
	        return "profile";
	    }

}
