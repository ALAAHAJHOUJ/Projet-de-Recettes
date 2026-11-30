package com.example.demo.securite;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import org.springframework.security.core.AuthenticationException;
import java.io.IOException;


@Component
public class CustomAuthEntryPoint implements AuthenticationEntryPoint {



    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {

        response.setStatus(403);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\":\"Non authentifié\"}");
    }
}
