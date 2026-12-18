package com.hari.hiretrack.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Protects /api/** endpoints (except /api/auth/** and /api/health).
 * The frontend sends the JWT as: Authorization: Bearer <token>
 */
@Component
public class JwtAuthInterceptor implements HandlerInterceptor {
    private final JwtUtil jwtUtil;

    public JwtAuthInterceptor(JwtUtil jwtUtil) { this.jwtUtil = jwtUtil; }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())
                || path.startsWith("/api/auth") || path.equals("/api/health")) {
            return true;
        }
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            return reject(response, "Missing Authorization token");
        }
        try {
            JwtUtil.Claims claims = jwtUtil.validate(header.substring(7));
            request.setAttribute("userEmail", claims.email());
            request.setAttribute("userRole", claims.role());
            return true;
        } catch (IllegalArgumentException ex) {
            return reject(response, ex.getMessage());
        }
    }

    private boolean reject(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("{\"status\":401,\"error\":\"Unauthorized\",\"message\":\""
                + message + "\"}");
        return false;
    }
}

