package com.springsecurity.services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {


    public static final long jwt_token_valid  = 5*60*60;
    public static final String jwt_secret  = "jxgEQe.XHuPq8VdbyYFNkAN.dudQ0903YUn4";

    private Claims getAllClaimsFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwt_secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.parser()
                .verifyWith(key)   // reemplaza setSigningKey
                .build()
                .parseSignedClaims(token) // reemplaza parseClaimsJws
                .getPayload();
    }
    public <T> T getClaimFromToken(String token , Function<Claims,T> claimsresolver)
    {
        final var claims = getAllClaimsFromToken(token);
        return claimsresolver.apply(claims);
    }

    private Date getExpirationFromToken(String token)
    {
        return getClaimFromToken(token,Claims::getExpiration);
    }


    private  Boolean itTokenExpired(String token)
    {
        final var expirationDate =getExpirationFromToken(token);
        return expirationDate.before(new Date());

    }
    public String getUsernameFromToken(String token)
    {
        return getClaimFromToken(token,Claims::getSubject);
    }

    public String generateToken(UserDetails userDetails){
        final Map<String,Object> claims = Collections.singletonMap("ROLES",userDetails.getAuthorities().toString());
        return getToken(claims,userDetails.getUsername());
    }



    private String getToken(Map<String,Object> claims,String subject)
    {
        final var key = Keys.hmacShaKeyFor(jwt_secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() +jwt_token_valid *1000)).signWith(key).compact();

    }


    public Boolean validateTocken(String token , UserDetails userDetails)
    {
        final var  usernameFromUserDetails = userDetails.getUsername();
        final var  usernameFromJwt = getUsernameFromToken(token);
        return (usernameFromUserDetails.equals(usernameFromJwt) && !itTokenExpired(token));
    }
}
