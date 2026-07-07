//package com.rohan.spendanalyzer.controller;
////ADD THIS
//import com.rohan.spendanalyzer.dto.request.RegisterRequest;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.rohan.spendanalyzer.dto.response.UserResponse;
//import com.rohan.spendanalyzer.service.AuthService;
//
//import jakarta.validation.Valid;
//
//@RestController
//
//@RequestMapping("/api/auth")
//public class AuthController {
//    @Autowired
//	private AuthService authService;
//	
//	@PostMapping("/register")
//	public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request)
//	{
//		UserResponse response=authService.register(request);
//		
//		return ResponseEntity.status(HttpStatus.CREATED).body(response);
//				
//	
//	}
//	
//	
//}

package com.rohan.spendanalyzer.controller;

import com.rohan.spendanalyzer.dto.request.LoginRequest;
import com.rohan.spendanalyzer.dto.request.RegisterRequest;
import com.rohan.spendanalyzer.dto.response.LoginResponse;
import com.rohan.spendanalyzer.dto.response.UserResponse;
import com.rohan.spendanalyzer.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    
     @PostMapping("/login")
     public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
    	  
    	    LoginResponse response=authService.login(request);
    	    
    	    return ResponseEntity.ok(response);
     }
     
}
//package com.rohan.spendanalyzer.controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    @GetMapping("/test")
//    public String test() {
//        return "working";
//    }
//}