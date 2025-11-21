package com.example.dealerinventory.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterDealerRequest {

    @NotNull
    private String name;
    @NotNull
    private String email;
    @NotNull
    private String password;
}
