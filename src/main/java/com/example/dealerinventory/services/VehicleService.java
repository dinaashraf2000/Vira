package com.example.dealerinventory.services;// قم بالتأكد من استيراد الكلاسات التالية
import com.example.dealerinventory.entities.Vehicle;
import com.example.dealerinventory.repositories.VehicleRepository;
import com.example.dealerinventory.security.AuthService;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Filter;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class VehicleService {

    private final EntityManager entityManager;
    private final VehicleRepository vehicleRepository;
    private final AuthService authService;


    public List<Vehicle> getAllVehiclesForCurrentTenant() {
        Session session = entityManager.unwrap(Session.class);
        Filter filter = null;
        List<Vehicle> vehicles = Collections.emptyList();

        try {

            filter = session.enableFilter("tenantFilter");
            filter.setParameter("tenantId", authService.getCurrentTenantId());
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