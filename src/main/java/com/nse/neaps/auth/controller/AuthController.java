package com.nse.neaps.auth.controller;

import com.nse.neaps.auth.dto.LoginRequest;
import com.nse.neaps.auth.dto.LoginResponse;
import com.nse.neaps.auth.entity.User;
import com.nse.neaps.auth.repository.UserRepository;
import com.nse.neaps.auth.service.CustomUserDetailsService;
import com.nse.neaps.auth.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    CustomUserDetailsService userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;


    @GetMapping("/check/{id}")
    public String check(@PathVariable Long id
    ) {
        log.info("Auth service running "+id);
        return "Auth service running "+id;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) throws Exception {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String token = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(new LoginResponse(token));
    }


}

