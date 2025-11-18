package com.practice.parking.Controller;

import com.practice.parking.Entity.Tariff;
import com.practice.parking.PayLoad.TariffDTO;
import com.practice.parking.PayLoad.VehicleDTO;
import com.practice.parking.PayLoad.VehicleParkingDTO;
import com.practice.parking.Service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parking")
public class VehicleController {

    @Autowired
    VehicleService vehicleService;

    @PostMapping("/vehicle")
   // http://localhost:8080/api/parking/vehicle
    public ResponseEntity<VehicleDTO> vehicleEntry(@Valid @RequestBody VehicleDTO vehicleDTO){
        VehicleDTO vehicle = vehicleService.vehicleEntry(vehicleDTO);
        return new ResponseEntity<>(vehicle, HttpStatus.CREATED);
    }
    @GetMapping("/vehicle/{vehicleNumber}")
    // http://localhost:8080/api/parking/vehicle/1234
    public ResponseEntity<?> vehicleDetails(@PathVariable String vehicleNumber){
        VehicleParkingDTO vehicleParkingDetails = vehicleService.vehicleDetails(vehicleNumber);
         if(vehicleParkingDetails == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle Not found");
        return new ResponseEntity<>(vehicleParkingDetails, HttpStatus.OK);
    }
    @GetMapping("/allVehicles")
    // http://localhost:8080/api/parking/allVehicles
    public ResponseEntity<List<VehicleDTO>> getAllVehicle(){
       List<VehicleDTO> listOfVehicles = vehicleService.getAllVehicle();
        return new ResponseEntity<>(listOfVehicles,HttpStatus.OK);
    }
    @PostMapping("/tariff")
    // http://localhost:8080/api/parking/tariff
    public ResponseEntity<TariffDTO> parkingTariff(@Valid @RequestBody TariffDTO tariffDTO){
        TariffDTO tariff = vehicleService.tariffEntry(tariffDTO);
        return new ResponseEntity<>(tariff,HttpStatus.OK);
    }
    @GetMapping("/allTariffs")
    // http://localhost:8080/api/parking/allTariffs
    public ResponseEntity<List<TariffDTO>> getAllTariffs(){
        List<TariffDTO> listOfTariffs = vehicleService.getAllTariffs();
        return new ResponseEntity<>(listOfTariffs,HttpStatus.OK);
    }
    @PutMapping("/tariff/{tariffId}")
    // http://localhost:8080/api/parking/tariff/1
    public ResponseEntity<TariffDTO> putTariffDetails(@PathVariable Long tariffId,@RequestBody TariffDTO tariffDTO){
        TariffDTO tariff =   vehicleService.putTariffDetails(tariffId,tariffDTO);
        return new ResponseEntity<>(tariff,HttpStatus.OK);
    }
    @DeleteMapping("/tariff/{duration}")
    //http://localhost:8080/api/parking/tariff/1.5773269444444444
    public ResponseEntity<String> deleteTariffDetails(@PathVariable Double duration){
        String status = vehicleService.deleteTariffDetails(duration);
        return new ResponseEntity<>(status,HttpStatus.OK);
    }





}
