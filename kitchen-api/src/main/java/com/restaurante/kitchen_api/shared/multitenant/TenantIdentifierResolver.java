package com.restaurante.kitchen_api.shared.multitenant;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.stereotype.Component;

@Component
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver<Long> {

    @Override
    public Long resolveCurrentTenantIdentifier() {
        Long tenantId = TenantContext.getCurrentTenant();
        
        // A MÁGICA QUE CORRIGE SEU ERRO DE STARTUP:
        // Se for null (como na inicialização do sistema), retornamos um valor "falso" 
        // apenas para o Hibernate conseguir montar as consultas.
        if (tenantId == null) {
            return -1L; 
        }
        
        return tenantId;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}