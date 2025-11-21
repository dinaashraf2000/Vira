package com.example.dealerinventory.dtos;

import com.example.dealerinventory.entities.Dealer;
import com.example.dealerinventory.entities.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
@Data
public class VehicleDto {

    private String id;

    private String tenantId;

    private String model;

    private BigDecimal price;

    private Dealer dealerId;

    private Status status ;
}
