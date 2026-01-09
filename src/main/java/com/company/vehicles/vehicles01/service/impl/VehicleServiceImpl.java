package com.company.vehicles.vehicles01.service.impl;

import org.springframework.stereotype.Service;

import com.company.vehicles.vehicles01.dto.OperationResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleStockRequestDto;
import com.company.vehicles.vehicles01.entity.Vehicle;
import com.company.vehicles.vehicles01.exception.ConflictException;
import com.company.vehicles.vehicles01.exception.ResourceNotFoundException;
import com.company.vehicles.vehicles01.mapper.VehicleMapper;
import com.company.vehicles.vehicles01.repository.VehicleRepository;
import com.company.vehicles.vehicles01.service.VehicleService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    public VehicleServiceImpl(VehicleRepository vehicleRepository, VehicleMapper vehicleMapper) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
    }

    @Override
    public List<VehicleResponseDto> getAllActiveVehicles() {
        return vehicleRepository.findByDeleted("N").stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VehicleResponseDto> getLowStockExpensiveVehicles() {

        return vehicleRepository.findByDeletedAndPriceGreaterThanAndStockLessThan("N", 20000.0, 10).stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OperationResponseDto deleteByModel(String model) {
        Vehicle vehicle = vehicleRepository.findByModel(model)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        if ("S".equals(vehicle.getDeleted())) {
            throw new ConflictException("Vehicle already deleted");
        }

        vehicle.setDeleted("S");
        vehicleRepository.save(vehicle);
        return new OperationResponseDto("Vehicle deleted successfully");
    }

    @Override
    public VehicleResponseDto updateStock(VehicleStockRequestDto request) {
        Vehicle vehicle = vehicleRepository.findById(request.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        vehicle.setStock(request.getStock());
        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return vehicleMapper.toDto(savedVehicle);
    }
}