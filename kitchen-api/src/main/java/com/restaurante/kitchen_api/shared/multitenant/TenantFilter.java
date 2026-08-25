package com.restaurante.kitchen_api.shared.multitenant;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.restaurante.kitchen_api.shared.globalexception.RegraNegocioException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TenantFilter extends OncePerRequestFilter{
    private static final String TENANT_HEADER = "X-Empresa-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
            throws ServletException, IOException {
        
        String empresaIdHeader = request.getHeader(TENANT_HEADER);

        if (empresaIdHeader != null && !empresaIdHeader.isEmpty()) {
            try {
                TenantContext.setCurrentTenant(Long.valueOf(empresaIdHeader));
            } catch (NumberFormatException e) {
                throw new RegraNegocioException("ID da empresa Invalido");
            }
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}