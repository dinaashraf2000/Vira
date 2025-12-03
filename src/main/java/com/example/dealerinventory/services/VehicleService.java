package com.example.dealerinventory.services;// قم بالتأكد من استيراد الكلاسات التالية
import com.example.dealerinventory.context.TenantContext;
import com.example.dealerinventory.dtos.AddVehicleRequst;
import com.example.dealerinventory.dtos.VehicleDto;
import com.example.dealerinventory.entities.Vehicle;
import com.example.dealerinventory.exceptions.DealerNotFoundException;
import com.example.dealerinventory.mappers.VehicleMapper;
import com.example.dealerinventory.repositories.VehicleRepository;
import com.example.dealerinventory.security.AuthService;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Filter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class VehicleService {

    private final EntityManager entityManager;
    private final VehicleRepository vehicleRepository;
    private final AuthService authService;
private final VehicleMapper vehicleMapper;

    public VehicleDto addVehicle(AddVehicleRequst requst) {
        var currentTenantId = TenantContext.getTenantId();
        var dealer=authService.getCurrentDealer();
        if (currentTenantId == null) {
            throw new IllegalStateException("Tenant ID is missing. Check your TenantIdFilter configuration.");
        }
        var vehicle = vehicleMapper.toEntity(requst);
        vehicle.setTenantId(currentTenantId);
        vehicle.setDealer(dealer);
        if(dealer!=null) {
            var savedVehicle = vehicleRepository.save(vehicle);
            var vehicleDto = vehicleMapper.toDto(savedVehicle);
            vehicleDto.setDealerId(dealer.getId());
            return vehicleDto;
        }
        else  {
          throw new DealerNotFoundException("Dealer not found");
        }
    }

    public List<Vehicle> getAllVehiclesForCurrentTenant() {
        Session session = entityManager.unwrap(Session.class);
        Filter filter = null;
        List<Vehicle> vehicles = Collections.emptyList();

        try {

            filter = session.enableFilter("tenantFilter");
            filter.setParameter("tenantId",TenantContext.getTenantId());
            filter.validate();

            vehicles = vehicleRepository.findAll();

            return vehicles;

        } catch (Exception e) {
            System.err.println("Error fetching vehicles with tenant filter: " + e.getMessage());
            return Collections.emptyList();
        } finally {
            if (filter != null) {
                session.disableFilter("tenantFilter");
            }
        }
    }
}