package com.clothstore.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clothstore.model.User;
import com.clothstore.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User user) {
	    return authService.register(user);
	}




    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginReq) {
        return authService.login(loginReq.get("email"), loginReq.get("password"));
    }

}
