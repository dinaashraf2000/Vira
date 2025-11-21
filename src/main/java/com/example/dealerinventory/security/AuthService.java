package com.example.dealerinventory.security;

import com.example.dealerinventory.entities.Dealer;
import com.example.dealerinventory.entities.SubscriptionType;
import com.example.dealerinventory.repositories.DealerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
private final DealerRepository dealerRepository;
    public Dealer getCurrentDealer() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var Id = (String) authentication.getPrincipal();
        var dealer = dealerRepository.findById(Id).orElse(null);
        return dealer;
    }

    public String getCurrentTenantId() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var Id = (String) authentication.getPrincipal();
        var dealer = dealerRepository.findById(Id).orElse(null);
        return dealer.getTenantId();
    }
    public SubscriptionType getSubscriptionType() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var Id =(String) authentication.getPrincipal();
        var dealer= dealerRepository.findById(Id).orElse(null);
        return dealer.getSubscriptionType();
    }
}