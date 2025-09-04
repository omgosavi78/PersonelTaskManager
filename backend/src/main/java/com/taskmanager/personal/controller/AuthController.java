package com.taskmanager.personal.controller;

import com.taskmanager.personal.dto.AuthResponse;
import com.taskmanager.personal.dto.LoginRequest;
import com.taskmanager.personal.dto.RegisterRequest;
import com.taskmanager.personal.dto.UserDto;
import com.taskmanager.personal.entity.User;
import com.taskmanager.personal.service.UserService;
import com.taskmanager.personal.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
            
            User user = (User) authentication.getPrincipal();
            String token = jwtUtil.generateToken(user);
            UserDto userDto = userService.convertToDto(user);
            
            return ResponseEntity.ok(new AuthResponse(token, userDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid email or password");
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            UserDto userDto = userService.createUser(registerRequest);
            
            // Auto-login after registration
            Optional<User> user = userService.findByEmail(registerRequest.getEmail());
            if (user.isPresent()) {
                String token = jwtUtil.generateToken(user.get());
                return ResponseEntity.ok(new AuthResponse(token, userDto));
            }
            
            return ResponseEntity.ok(userDto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
