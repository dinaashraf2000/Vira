package com.example.dealerinventory.services;

import com.example.dealerinventory.context.TenantContext;
import com.example.dealerinventory.dtos.DealerDto;
import com.example.dealerinventory.dtos.RegisterDealerRequest;
import com.example.dealerinventory.exceptions.CurentDealerException;
import com.example.dealerinventory.exceptions.DealerNotFoundException;
import com.example.dealerinventory.mappers.DealerMapper;
import com.example.dealerinventory.repositories.DealerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@AllArgsConstructor
public class DealerService implements UserDetailsService {
    private final DealerRepository dealerRepository;
    private final DealerMapper dealerMapper;

    public UserDetails loadUserByUsername(String email) throws DealerNotFoundException {
        var dealer=dealerRepository.findByEmail(email).orElseThrow(() -> new DealerNotFoundException("Dealer not found"));

        return new User(dealer.getEmail(),
                dealer.getPassword(),
                Collections.emptyList());
    }

    public DealerDto creatDealer(RegisterDealerRequest request,String password) {
        String currentTenantId = TenantContext.getTenantId();

        if (currentTenantId == null) {
            throw new IllegalStateException("Tenant ID is missing. Check your TenantIdFilter configuration.");
        }

        if(dealerRepository.findByEmailAndTenantId(request.getEmail(),currentTenantId).isPresent()){
throw new CurentDealerException( "Email already exists");
        }

        var dealer = dealerMapper.toEntity(request);
        dealer.setPassword(password);
        var savedDealer = dealerRepository.save(dealer);
        var dealerDto = dealerMapper.toDto(savedDealer);
        return dealerDto;
    }

}
