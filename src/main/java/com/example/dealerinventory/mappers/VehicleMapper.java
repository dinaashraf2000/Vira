package com.example.dealerinventory.mappers;

import com.example.dealerinventory.dtos.AddVehicleRequst;
import com.example.dealerinventory.dtos.VehicleDto;
import com.example.dealerinventory.entities.Vehicle;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    VehicleDto toDto(Vehicle vehicle);
    Vehicle toEntity(AddVehicleRequst request);
}
