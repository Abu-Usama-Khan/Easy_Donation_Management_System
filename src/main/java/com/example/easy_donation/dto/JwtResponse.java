package com.example.easy_donation.dto;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@RequiredArgsConstructor
public class JwtResponse {
    private final String accessToken;
    private final String tokenType = "Bearer";
    private final Date expiration;
    private final String role;
}
