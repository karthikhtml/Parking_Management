package com.practice.parking.PayLoad;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleParkingDTO {
    private Long id;
    @NotBlank
    private String vehicleNumber;  // 4-digit vehicle number
    @NotBlank
    private String vehicleType;    // car, bike, truck
    @NotBlank
    private String brand;          // Mandatory brand
    @NotBlank
    private String colour;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private double durationHours;
    private double tariffAmount;
}
