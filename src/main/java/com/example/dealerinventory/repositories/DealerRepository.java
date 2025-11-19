package com.example.dealerinventory.repositories;

import com.example.dealerinventory.entities.Dealer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealerRepository extends JpaRepository<Dealer, Integer> {
}
