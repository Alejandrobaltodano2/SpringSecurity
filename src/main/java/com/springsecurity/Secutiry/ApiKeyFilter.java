package com.springsecurity.Secutiry;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

public class ApiKeyFilter extends OncePerRequestFilter {

    private static  final String api_key = "mykey";
    private static  final String api_key_header = "api_key";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try{
            final var apikeyOptional = Optional.of(request.getHeader(api_key_header));
            final var apikey = apikeyOptional.orElseThrow(()-> new BadCredentialsException("No header  Api key"));
            if(!apikey.equals(apikey))
            {
                throw new BadCredentialsException("Invalid api Key");
            }

        } catch (Exception e){
            throw new BadCredentialsException("Invalid api Key");
        }

        filterChain.doFilter(request,response);
    }

}
