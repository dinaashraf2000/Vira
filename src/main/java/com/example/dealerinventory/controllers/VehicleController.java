package com.example.dealerinventory.controllers;

import com.example.dealerinventory.context.TenantContext;
import com.example.dealerinventory.dtos.AddVehicleRequst;
import com.example.dealerinventory.dtos.VehicleDto;
import com.example.dealerinventory.mappers.VehicleMapper;
import com.example.dealerinventory.repositories.VehicleRepository;
import com.example.dealerinventory.services.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicle")
public class VehicleController {
    private final VehicleService vehicleService;
    private final VehicleMapper vehicleMapper;
    private final VehicleRepository vehicleRepository;

    @PostMapping("/add")
    public ResponseEntity<VehicleDto>addVehicle(@RequestBody AddVehicleRequst requst) {
        String currentTenantId = TenantContext.getTenantId();

        if (currentTenantId == null) {
            throw new IllegalStateException("Tenant ID is missing. Check your TenantIdFilter configuration.");
        }
        var vehicle = vehicleMapper.toEntity(requst);
        vehicle.setTenantId(currentTenantId);
        var savedVehicle = vehicleRepository.save(vehicle);
        var vehicleDto = vehicleMapper.toDto(savedVehicle);
        return ResponseEntity.ok(vehicleDto);
    }
}
