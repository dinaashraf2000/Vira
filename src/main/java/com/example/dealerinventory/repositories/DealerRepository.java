package com.example.dealerinventory.repositories;

import com.example.dealerinventory.entities.Dealer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DealerRepository extends JpaRepository<Dealer, String> {
    Optional<Dealer> findByEmail(String email);

    Optional<Dealer> findByEmailAndTenantId(@NotNull String email, String currentTenantId);
}
