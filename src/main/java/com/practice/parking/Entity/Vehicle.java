package com.practice.parking.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    @Size(min = 4, max = 4)
    private String vehicleNumber;  // 4-digit vehicle number
    @NotNull
    private String vehicleType;    // car, bike, truck
    @NotNull
    private String brand;          // Mandatory brand
    @NotNull
    private String colour;         // Mandatory colour
    private LocalDateTime inTime;  // Timestamp for entry (Not required in POJO for API)

}
