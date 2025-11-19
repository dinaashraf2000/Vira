package com.example.dealerinventory.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "vehicles", schema = "vehiclestore")
public class Vehicle {
    @Id
    @ColumnDefault("(uuid())")
    @Column(name = "id")
    private String id;

    @Size(max = 100)
    @NotNull
    @Column(name = "tenant_id")
    private String tenantId;

    @ManyToOne
    @JoinColumn(name = "dealer_id")
    private Dealer dealer;


    @Column(name = "model")
    private String model;

    @Column(name = "price")
    private BigDecimal price;

    @Size(max = 20)
    @Column(name = "status")
    private String status;

}