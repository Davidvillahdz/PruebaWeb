package com.company.vehicles.vehicles01.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.company.vehicles.vehicles01.entity.Vehicle;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByDeleted(String deleted);

    List<Vehicle> findByDeletedAndPriceGreaterThanAndStockLessThan(String deleted, Double price, Integer stock);

    Optional<Vehicle> findByModel(String model);
}
