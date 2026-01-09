package com.company.vehicles.vehicles01.mapper;

import org.springframework.stereotype.Component;
import com.company.vehicles.vehicles01.dto.VehicleResponseDto;
import com.company.vehicles.vehicles01.entity.Vehicle;

@Component
public class VehicleMapper {
    public VehicleResponseDto toDto(Vehicle vehicle) {
        if (vehicle == null)
            return null;
        return new VehicleResponseDto(
                vehicle.getId(),
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getPrice(),
                vehicle.getStock());
    }
}
