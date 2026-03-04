package com.example.easy_donation.controller;
import com.example.easy_donation.dto.JwtResponse;
import com.example.easy_donation.dto.UserLogin;
import com.example.easy_donation.security.utilities.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/")
@RequiredArgsConstructor
public class AuthController {
    AuthenticationManager authenticationManager;
    JwtUtils jwtUtils;

    @PostMapping("login")
    public ResponseEntity<JwtResponse> login(@RequestBody UserLogin user) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(), user.getPassword())
        );

        String role =  auth.getAuthorities().iterator().next().getAuthority();

        String token = jwtUtils.generateJwtToken(user.getEmail(),
               role);

        JwtResponse response = new JwtResponse(token,
                jwtUtils.getExpiration(token),
                role
        );
        return ResponseEntity.ok(response);
    }
}
