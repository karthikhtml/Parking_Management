package com.practice.parking.PayLoad;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {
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
}
