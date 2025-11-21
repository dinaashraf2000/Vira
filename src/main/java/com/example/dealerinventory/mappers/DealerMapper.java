package com.example.dealerinventory.mappers;

import com.example.dealerinventory.dtos.DealerDto;
import com.example.dealerinventory.dtos.RegisterDealerRequest;
import com.example.dealerinventory.entities.Dealer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DealerMapper {
    DealerDto toDto(Dealer dealer);
    Dealer toEntity(RegisterDealerRequest request);
}
