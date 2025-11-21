package com.example.dealerinventory.controllers;

import com.example.dealerinventory.dtos.DealerDto;
import com.example.dealerinventory.dtos.RegisterDealerRequest;
import com.example.dealerinventory.mappers.DealerMapper;
import com.example.dealerinventory.repositories.DealerRepository;
import com.example.dealerinventory.services.DealerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dealer")
@AllArgsConstructor
public class DealerController {
    private final DealerService dealerService;
    private final PasswordEncoder passwordEncoder;
@PostMapping
    public ResponseEntity<DealerDto> creatDealer(@RequestBody RegisterDealerRequest request) {
    var password= passwordEncoder.encode(request.getPassword());

    var dealerDto = dealerService.creatDealer(request,password);
    return ResponseEntity.status(HttpStatus.CREATED).body(dealerDto);
    }
}
