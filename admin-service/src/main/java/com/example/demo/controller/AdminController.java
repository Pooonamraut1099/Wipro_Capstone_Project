package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.LoginRequest;
import com.example.demo.model.Admin;
import com.example.demo.service.AdminService;

@RestController
@RequestMapping("/admins")
public class AdminController {
	
	 @Autowired
	 private AdminService adminService;
	 
	 @PostMapping("/register")
	    public Admin register(@RequestBody Admin admin) {
	        return adminService.register(admin);
	    }
	 
	 @PostMapping("/login")
	 public Admin login(@RequestBody LoginRequest request) {
	     return adminService.login(
	         request.getUsername(),
	         request.getPassword()
	     );
	 }
}
