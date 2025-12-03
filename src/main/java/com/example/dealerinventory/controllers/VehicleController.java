package com.example.dealerinventory.controllers;

import com.example.dealerinventory.context.TenantContext;
import com.example.dealerinventory.dtos.AddVehicleRequst;
import com.example.dealerinventory.dtos.VehicleDto;
import com.example.dealerinventory.entities.Vehicle;
import com.example.dealerinventory.services.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicle")
public class VehicleController {
    private final VehicleService vehicleService;


    @PostMapping("/add")
    public ResponseEntity<VehicleDto>addVehicle(@RequestBody AddVehicleRequst requst) {
        var vehicleDto=vehicleService.addVehicle(requst);
      return ResponseEntity.ok(vehicleDto);
  }
  @GetMapping
  public List<Vehicle> getVehicles() {
     return vehicleService.getAllVehiclesForCurrentTenant();
  }
}
