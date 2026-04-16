package com.tinyurl.tinyurl.security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class ApiKeyFilter implements Filter {

    private static final String API_KEY = "my-secret-key";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        System.out.println("Filter hitting path: " + req.getRequestURI());

        String requestKey = req.getHeader("x-api-key");
        if (API_KEY.equals(requestKey)) {
            chain.doFilter(request, response); // Key matches, continue
        } else {
            res.setStatus(401);
            res.getWriter().write("Unauthorized: Invalid API Key");
        }
    }
}