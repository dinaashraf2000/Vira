package com.example.dealerinventory.interceptor;

import com.example.dealerinventory.context.TenantContext;
import com.example.dealerinventory.entities.TenantAware;
import org.hibernate.EmptyInterceptor;
import org.hibernate.type.Type;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class TenantInterceptor extends EmptyInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(TenantInterceptor.class);

    @Override
    public boolean onSave(Object entity, Serializable id, Object[] state, String[] propertyNames, Type[] types) {
        if (entity instanceof TenantAware) {
            TenantAware tenantEntity = (TenantAware) entity;
            String tenantId = TenantContext.getTenantId();

            if (tenantId == null) {
                logger.error("Attempted to save entity without a Tenant ID in context. Entity: {}", entity.getClass().getSimpleName());
                throw new IllegalStateException("Tenant ID must be set in context before saving a TenantAware entity.");
            }

            for (int i = 0; i < propertyNames.length; i++) {
                if ("tenantId".equals(propertyNames[i])) {
                    state[i] = tenantId;
                    logger.info("Intercepted 'onSave' for entity {} with Tenant ID: {}", entity.getClass().getSimpleName(), tenantId);
                    return true;
                }
            }
        }
        return false;
    }
}