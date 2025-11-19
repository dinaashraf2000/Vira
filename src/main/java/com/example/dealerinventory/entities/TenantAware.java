package com.example.dealerinventory.entities;

public interface TenantAware {
    String getTenantId();
    void setTenantId(String tenantId);
}