package com.example.dealerinventory.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "vehicles", schema = "vehiclestore")
public class Vehicle {
    @Id
    @UuidGenerator
    @Column(name = "id")
    private String id;

    @Column(name = "tenant_id")
    private String tenantId;

    @ManyToOne
    @JoinColumn(name = "dealer_id")
    @JsonBackReference("dealer-vehicles-link")
    private Dealer dealer;


    @Column(name = "model")
    private String model;

    @Column(name = "price")
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status = Status.valueOf("AVAILABLE");

}