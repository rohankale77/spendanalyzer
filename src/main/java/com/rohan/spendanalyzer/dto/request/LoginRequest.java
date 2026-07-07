package com.rohan.spendanalyzer.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
	@Email
	@NotBlank(message="Enter a valid email")
	String email;
	
	@NotBlank(message="Password is required")
	String password;
	
	
	//No ARgument constructor
	public LoginRequest() {}
	
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}


}
