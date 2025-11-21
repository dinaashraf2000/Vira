package com.example.dealerinventory.filters;

import com.example.dealerinventory.security.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@AllArgsConstructor
public class JwtAuthentiicationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        if (request.getServletPath().equals("/auth/login") || request.getServletPath().equals("/auth/refresh")) {
            filterChain.doFilter(request, response);
            return;
        }

        var authHeader = request.getHeader("Authorization");
        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }

        var token = authHeader.replace("Bearer ","");
        if(!jwtService.validateToken(token)){
            filterChain.doFilter(request,response);
            return;
        }
        var userId = jwtService.getDealerIdFromToken(token);
        var subscriptionType = jwtService.getSubscriptionTypeFromToken(token);
        var status=jwtService.getStatusFromToken(token);
        var authentication = new UsernamePasswordAuthenticationToken(
                userId
                ,null
                , List.of(new SimpleGrantedAuthority("SubscriptionType_"+ subscriptionType))
        );
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request,response);
    }
}
