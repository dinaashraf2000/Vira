package com.example.dealerinventory.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "dealers", schema = "vehiclestore")
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class Dealer implements TenantAware {

    // 💡 الإصلاح الحاسم: استخدام UuidGenerator لتوليد معرّفات String تلقائياً.
    // هذا يحل مشكلة "must be manually assigned".
    @Id
    @UuidGenerator // يستخدم استراتيجية UUID الخاصة بـ Hibernate
    @Column(name = "id")
    private String id;

    // حقل المستأجر: يتم تعيينه بواسطة TenantInterceptor
    @Column(name = "tenant_id")
    private String tenantId;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "subscription_type")
    private SubscriptionType subscriptionType= SubscriptionType.valueOf("BASIC");

    @OneToMany(mappedBy = "dealer")
    @JsonManagedReference("dealer-vehicles")
    private Set<Vehicle> vehicles = new LinkedHashSet<>();

    // تنفيذ TenantAware
    @Override
    public String getTenantId() {
        return tenantId;
    }

    @Override
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }
}