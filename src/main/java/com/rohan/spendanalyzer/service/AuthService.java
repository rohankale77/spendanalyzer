package com.rohan.spendanalyzer.service;

import com.rohan.spendanalyzer.dto.request.LoginRequest;
import com.rohan.spendanalyzer.dto.request.RegisterRequest;
import com.rohan.spendanalyzer.dto.response.LoginResponse;
import com.rohan.spendanalyzer.dto.response.UserResponse;
import com.rohan.spendanalyzer.entity.User;
import com.rohan.spendanalyzer.repository.UserRepository;
import com.rohan.spendanalyzer.security.JwtUtil;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
	  @Autowired
      private UserRepository userRepo;
	  @Autowired
	  private BCryptPasswordEncoder passwordEncoder;
	  
	  @Autowired
	  private JwtUtil jwtUtil;
	  
	  
	   
	  public AuthService() {
	        System.out.println("===== AuthService Loaded =====");
	    }
	 public UserResponse register(RegisterRequest request) {
		 
		  if(userRepo.existsByEmail(request.getEmail())) {
			   throw new RuntimeException("User already registered");
		  }
		  
		  // Building the user object
		  
		  User user=new User();
		  user.setName(request.getName());
		  user.setEmail(request.getEmail());
          user.setPassword(passwordEncoder.encode(request.getPassword()));
          
          // save the user to the database
          User savedUser=userRepo.save(user);
          
          
          return new UserResponse( savedUser.getId(),
                  savedUser.getName(),
                  savedUser.getEmail(),
                  savedUser.getRole().name(),
                  savedUser.getCreatedAt()
              );
	 }
	 
	 
	 public LoginResponse login(LoginRequest request) 
	 {
	 User user=userRepo.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("User not found"));
	 
	   if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
		   throw new RuntimeException("Invalid Username or Password");
	   }
	  
	   String token=jwtUtil.generateToken(user.getEmail());
	   
	   return new LoginResponse(token,user.getName(),user.getRole().name());
		
	 }
}
