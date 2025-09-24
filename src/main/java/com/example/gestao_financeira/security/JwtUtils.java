package com.example.gestao_financeira.security;

import java.util.Date;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.example.gestao_financeira.adapters.security.UserPrincipal;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtils {
    
    @Value("${app.jwtSecret:mySecretKey}")
    private String jwtSecret;

    @Value("${app.jwtExpirationMs}")
    private int jwtExpirationMs;

    @Value("${app.jwtRefreshExpirationMs}")
    private int jwtRefreshExpirationMs;

    public String generateJwtToken(UserPrincipal userPrincipal){
        return generateTokenFromUsername(userPrincipal.getUsername(), jwtExpirationMs);        
    }

    public String generateRefreshToken(UserPrincipal userPrincipal){
        return generateTokenFromUsername(userPrincipal.getUsername(), jwtRefreshExpirationMs);
    }

    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails){
        return buildToken(extraClaims, userDetails, jwtExpirationMs);
    }

    public String generateTokenFromUsername(String username, long expiration){
        return Jwts.builder()
                   .subject(username)
                   .issuedAt(new Date())
                   .expiration(new Date(System.currentTimeMillis() + expiration))
                   .signWith(getSignInKey())
                   .compact();

    }

    public String buildToken(Map<String, Object> extraClaims, 
                            UserDetails userDetails, long expiration){
        return Jwts.builder()
                   .claims(extraClaims)
                   .subject(userDetails.getUsername())
                   .issuedAt(new Date(System.currentTimeMillis()))
                   .expiration(new Date(System.currentTimeMillis() + expiration))
                   .signWith(getSignInKey())
                   .compact();
    }

    public String getUsernameFromJwtToken(String token){
        return extractClaim(token, Claims::getSubject);
    }

    public Date getExpirationDateFromJwtToken(String token){
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                   .verifyWith(getSignInKey())
                   .build()
                   .parseSignedClaims(token)
                   .getPayload();
    }

    private Boolean isTokenExpired(String token){
        return getExpirationDateFromJwtToken(token).before(new Date());
    }

    public Boolean validateJwtToken(String token, UserDetails userDetails){
        final String username = getUsernameFromJwtToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public Boolean validateJwtToken(String token){
        try{
            Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token);
            return true;
        }catch(Exception e){
            return false;
        }
    }

    private SecretKeySpec getSignInKey(){  
        return (SecretKeySpec) Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

}
