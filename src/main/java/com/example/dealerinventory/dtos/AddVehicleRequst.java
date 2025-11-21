package com.example.dealerinventory.dtos;

import com.example.dealerinventory.entities.Status;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class AddVehicleRequst {

    private String model;

    private BigDecimal price;
}
