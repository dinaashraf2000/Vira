package com.example.dealerinventory.dtos;

import com.example.dealerinventory.entities.SubscriptionType;
import com.example.dealerinventory.entities.Vehicle;
import jakarta.persistence.*;
import lombok.Data;

import java.util.LinkedHashSet;
import java.util.Set;

@Data
public class DealerDto {

    private String id;

    private String tenantId;

    private String name;

    private String email;

    private SubscriptionType subscriptionType;

    private Set<Vehicle> vehicles = new LinkedHashSet<>();
}
