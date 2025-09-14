package com.microservices.apiGateway.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(0)
public class UserHeader implements Filter {

    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // 1️⃣ Get Authentication from Security Context
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();

            // 2️⃣ Extract desired claims (e.g., preferred_username)
            String username = jwt.getClaimAsString("preferred_username");
            String email = jwt.getClaimAsString("email");

            request.setAttribute("X-User", username);
            request.setAttribute("X-Email", email);

            response.setHeader("X-User", username);
            response.setHeader("X-Email", email);
            System.out.println(username);
            System.out.println(email);
        }

        // Continue without wrapping if no authenticatio
        filterChain.doFilter(request, response);
    }
}
