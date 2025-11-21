package com.example.dealerinventory.filters;

import com.example.dealerinventory.context.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@AllArgsConstructor
@Component
public class TenantIdFilter extends OncePerRequestFilter {
    private final TenantContext tenantContext;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1. استخراج رأس X-Tenant-Id
        String tenantId = request.getHeader("X-Tenant-Id");

        // 2. التحقق من وجوده
        if (tenantId == null || tenantId.trim().isEmpty()) {
            // فقدان الرأس => إرجاع خطأ 400
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            response.setContentType("application/json");
            // يمكنك إضافة جسم استجابة يوضح الخطأ
            response.getWriter().write("{\"error\": \"Missing X-Tenant-Id header\"}");
            return;
        }

        tenantContext.setTenantId(tenantId);

        try {
            filterChain.doFilter(request, response);
        }
        finally {
            tenantContext.clear();
        }
    }
}