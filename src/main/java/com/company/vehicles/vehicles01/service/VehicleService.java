package com.company.vehicles.vehicles01.service;

import com.company.vehicles.vehicles01.dto.OperationResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleStockRequestDto;
import java.util.List;

public interface VehicleService {

    List<VehicleResponseDto> getAllActiveVehicles();

    List<VehicleResponseDto> getLowStockExpensiveVehicles();

    OperationResponseDto deleteByModel(String model);

    VehicleResponseDto updateStock(VehicleStockRequestDto request);
}