package com.clothstore.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

//import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.clothstore.model.Role;
import com.clothstore.model.User;
import com.clothstore.repository.UserRepository;
import com.clothstore.security.JwtUtil;

@Service
public class AuthService {

	    @Autowired private UserRepository userRepo;
	    @Autowired private PasswordEncoder passwordEncoder;
	    @Autowired private JwtUtil jwtUtil;

	    public ResponseEntity<User> register(User user) {
	        if (userRepo.findByEmail(user.getEmail()) != null) {
	            throw new RuntimeException("User already exists");
	        }

	        if (user.getRole() == null) {
	            user.setRole(Role.CUSTOMER);
	        }

	        user.setPassword(passwordEncoder.encode(user.getPassword()));
	        User savedUser = userRepo.save(user);

	        return ResponseEntity.ok(savedUser);
	    }


	    public ResponseEntity<?> login(String email, String password) {
	        Optional<User> userOpt = userRepo.findByEmail(email);

	        if (userOpt.isEmpty()) {
	            return ResponseEntity.status(401).body("User not found");
	        }

	        User user = userOpt.get();
	        if (!passwordEncoder.matches(password, user.getPassword())) {
	            return ResponseEntity.status(401).body("Invalid credentials");
	        }

	        String token = jwtUtil.generateToken(user.getEmail());
	        Map<String, String> response = new HashMap<>();
	        response.put("token", token);
	        response.put("role", user.getRole().name());
	        return ResponseEntity.ok(response);
	    }
	


}
