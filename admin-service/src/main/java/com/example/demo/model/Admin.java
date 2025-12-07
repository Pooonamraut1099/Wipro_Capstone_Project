package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "admin")
public class Admin {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int adminId;

	    private String adminName;
	    private String username;
	    private String password;
	    private String email;
	    private String mobileNo;

	    @Enumerated(EnumType.STRING)
	    private Status adminStatus;
	    private String token;

	    public String getToken() {
	        return token;
	    }

	    public void setToken(String token) {
	        this.token = token;
	    }


	    public enum Status {
	        YES, NO
	    }
}
