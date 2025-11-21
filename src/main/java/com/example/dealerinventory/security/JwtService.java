package com.example.dealerinventory.security;

import com.example.dealerinventory.entities.Dealer;
import com.example.dealerinventory.entities.Status;
import com.example.dealerinventory.entities.SubscriptionType;
import com.example.dealerinventory.exceptions.DealerNotFoundException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@AllArgsConstructor
public class JwtService {
    private final JwtConfig jwtConfig;

    public String generateAccessToken(Dealer dealer) {

        return generateToken(dealer, jwtConfig.getAccessTokenExpiration());
    }

    public String generateFreshToken(Dealer dealer) {

        return generateToken(dealer, jwtConfig.getRefreshTokenExpiration());
    }

    private String generateToken(Dealer dealer, long tokenExpiration) {
        final String secret = jwtConfig.getSecret();

        // CRITICAL FIX: Check if the secret is null or empty before calling .getBytes()
        if (secret == null || secret.isEmpty()) {
            throw new IllegalStateException("JWT secret key must be configured in JwtConfig and cannot be null or empty.");
        }
        String compact = Jwts.builder().setSubject(dealer.getId().toString())
                .setIssuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()  + tokenExpiration * 1000))
                .signWith(Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes()))
                .compact();
        return compact;
    }

    public boolean validateToken(String token){
        try {
            return getClaims(token).getExpiration().after(new Date());
        }catch (JwtException e){
            return false;
        }
    }
    public String getDealerIdFromToken(String token){

        return getClaims(token).getSubject();
    }

    public SubscriptionType getSubscriptionTypeFromToken(String token){
        return SubscriptionType.valueOf(getClaims(token).get("subscriptionType", String.class));
    }
    public Status getStatusFromToken(String token){
        return Status.valueOf(getClaims(token).get("status", String.class));
    }
    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
