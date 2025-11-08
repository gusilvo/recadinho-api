package com.recadinho.backend.Infra;

import java.io.IOException;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final Map<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private final Map<String, Long> blockUntil = new ConcurrentHashMap<>();
    
    private static final int MAX_REQUESTS = 50;
    private static final int TIME_WINDOW = 60;
    private static final int BLOCK_DURATION = 300;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                   FilterChain filterChain) throws ServletException, IOException {
        
        if (request.getRequestURI().startsWith("/product/")) {
            String clientIp = getClientIP(request);
            
            Long blockedUntil = blockUntil.get(clientIp);
            if (blockedUntil != null && blockedUntil > System.currentTimeMillis()) {
                response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                response.getWriter().write("Muitas requisições. Tente novamente mais tarde.");
                return;
            }
            int count = requestCounts.getOrDefault(clientIp, 0) + 1;
            requestCounts.put(clientIp, count);
            if (count == 1) {
                scheduleCounterReset(clientIp);
            }
            if (count > MAX_REQUESTS) {
                blockUntil.put(clientIp, System.currentTimeMillis() + (BLOCK_DURATION * 1000));
                response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                response.getWriter().write("Limite de requisições excedido.");
                return;
            }
        }
        
        filterChain.doFilter(request, response);
    }
    
    private void scheduleCounterReset(String clientIp) {
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                requestCounts.remove(clientIp);
            }
        }, (long) TIME_WINDOW * 1000);
    }
    
    private String getClientIP(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
