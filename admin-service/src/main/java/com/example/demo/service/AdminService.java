package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;

@Service
public class AdminService {
	
	 @Autowired
	 private AdminRepository adminRepository;
	 
	 public Admin register(Admin admin) {
	        admin.setAdminStatus(Admin.Status.YES);
	        return adminRepository.save(admin);
	    }
	 
	 public Admin login(String username, String password) {
	        Admin admin = adminRepository.findByUsername(username);
	        if (admin != null && admin.getPassword().equals(password)) {
	            return admin;
	        } else {
	            throw new RuntimeException("Invalid Admin Credentials");
	        }
	    }
}
