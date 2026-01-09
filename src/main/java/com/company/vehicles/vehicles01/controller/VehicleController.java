package com.company.vehicles.vehicles01.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.vehicles.vehicles01.dto.OperationResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleResponseDto;
import com.company.vehicles.vehicles01.dto.VehicleStockRequestDto;
import com.company.vehicles.vehicles01.service.VehicleService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public ResponseEntity<List<VehicleResponseDto>> getAll() {
        return ResponseEntity.ok(vehicleService.getAllActiveVehicles());
    }

    @GetMapping("/low-stock-expensive")
    public ResponseEntity<List<VehicleResponseDto>> getLowStockExpensive() {
        return ResponseEntity.ok(vehicleService.getLowStockExpensiveVehicles());
    }

    @PatchMapping("/delete/{model}")
    public ResponseEntity<OperationResponseDto> deleteByModel(@PathVariable String model) {
        return ResponseEntity.ok(vehicleService.deleteByModel(model));
    }

    @PatchMapping("/stock")
    public ResponseEntity<VehicleResponseDto> updateStock(@RequestBody VehicleStockRequestDto request) {
        return ResponseEntity.ok(vehicleService.updateStock(request));
    }
}
