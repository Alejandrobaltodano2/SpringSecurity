package com.springsecurity.Secutiry;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

public class CsrfCookieFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        var csrf_token = (CsrfToken)request.getAttribute(CsrfToken.class.getName());
        if (Objects.nonNull(csrf_token.getHeaderName()))
        {
           response.setHeader(csrf_token.getHeaderName(), csrf_token.getToken());

        }
        filterChain.doFilter(request,response);
    }
}
