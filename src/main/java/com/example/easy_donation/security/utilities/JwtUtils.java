package com.example.easy_donation.security.utilities;
import java.security.KeyPair;
import java.util.Date;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

@Component
public class JwtUtils {

    private final KeyPair key = Keys.keyPairFor(SignatureAlgorithm.RS256);

    public String generateJwtToken (String username, String role) {
        final long expirationDuration = 1000*60*15;
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expirationDuration))
                .signWith(key.getPrivate(),SignatureAlgorithm.RS256)
                .compact();
    }

    public boolean validate(String token) {
        parseClaims(token);
        return true;
    }

    public String getUsername(String token){
        return parseClaims(token).getSubject();
    }

    public Date getExpiration(String token){
        return parseClaims(token).getExpiration();
    }

    private Claims parseClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key.getPublic())
                    .build()
                    .parseClaimsJwt(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            System.out.println("JWT token expired");
            throw e;
        } catch (UnsupportedJwtException e) {
            System.out.println("Unsupported JWT token");
            throw e;
        } catch (MalformedJwtException e) {
            System.out.println("Invalid JWT token");
            throw e;
        } catch (io.jsonwebtoken.security.SignatureException e) {
            System.out.println("Invalid signature");
            throw e;
        } catch (IllegalArgumentException e) {
            System.out.println("Token claims string is empty");
            throw e;
        }
    }
}
