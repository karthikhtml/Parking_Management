package com.practice.parking.Service;

import com.practice.parking.Entity.Tariff;
import com.practice.parking.Entity.Vehicle;
import com.practice.parking.Exception.APIException;
import com.practice.parking.PayLoad.TariffDTO;
import com.practice.parking.PayLoad.VehicleDTO;
import com.practice.parking.PayLoad.VehicleParkingDTO;
import com.practice.parking.Respository.TariffRepository;
import com.practice.parking.Respository.VehicleRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService implements VehicleImp{

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    VehicleRepository vehicleRepository;
    @Autowired
    TariffRepository tariffRepository;
    private final Logger logger = LoggerFactory.getLogger(VehicleService.class);

    @Override
    public VehicleDTO vehicleEntry(VehicleDTO vehicleDTO) {

        Optional<Vehicle> existingVehicleInDb = vehicleRepository.findByVehicleNumber(vehicleDTO.getVehicleNumber());
        if(existingVehicleInDb.isPresent()){
            logger.error("Vehicle already existing with number: "+ vehicleDTO.getVehicleNumber());
            throw new APIException("Vehicle already existing with number: "+ vehicleDTO.getVehicleNumber());
        }
        vehicleDTO.setInTime(LocalDateTime.now());
      //  VehiclePojo vehiclePojo = modelMapper.map(vehicleDTO,VehiclePojo.class);
        Vehicle vehicle = modelMapper.map(vehicleDTO,Vehicle.class);
        //vehicle.setInTime(LocalDateTime.now());
        vehicleRepository.save(vehicle);
        VehicleDTO createdVehicleDTO = modelMapper.map(vehicle,VehicleDTO.class);
          logger.info(createdVehicleDTO.getVehicleNumber(),
                  createdVehicleDTO.getVehicleType(),
                  createdVehicleDTO.getInTime(),
                  createdVehicleDTO.getBrand()
          );
       return createdVehicleDTO;
    }

    @Override
    public VehicleParkingDTO vehicleDetails(String vehicleNumber) {
        Optional<Vehicle> existingVehicleInDb = vehicleRepository.findByVehicleNumber(vehicleNumber);
        if(existingVehicleInDb.isEmpty()){
            logger.error("Vehicle is not existing with number: "+ vehicleNumber);
            throw new APIException("Vehicle is not existing with number: "+ vehicleNumber);
        }
        LocalDateTime inTime = existingVehicleInDb.get().getInTime();
        VehicleParkingDTO vehicleDetails = modelMapper.map(existingVehicleInDb,VehicleParkingDTO.class);
        LocalDateTime outTime = LocalDateTime.now();
        vehicleDetails.setOutTime(outTime);

        long durationMillis = Duration.between(inTime, outTime).toMillis();
        double hours = durationMillis / (1000.0 * 60 * 60);
        vehicleDetails.setDurationHours(hours);
        double hourlyRate = 50.0;
        double amount = Math.ceil(hours) * hourlyRate;
        vehicleDetails.setTariffAmount(amount);
        return vehicleDetails;
    }


    public List<VehicleDTO> getAllVehicle() {
        List<Vehicle> allVehicleInDb = vehicleRepository.findAll();
        if(allVehicleInDb.isEmpty()){
            throw new APIException("No Vehicle parked till now");
        }
        List<VehicleDTO> allVehicleDTO =  allVehicleInDb.stream()
                .map(vehicle->modelMapper.map(vehicle,VehicleDTO.class)).toList();
        return allVehicleDTO;
    }

    @Override
    public TariffDTO tariffEntry(TariffDTO tariffDTO) {
          Tariff tariff = modelMapper.map(tariffDTO,Tariff.class);
        tariffRepository.save(tariff);
        return modelMapper.map(tariff,TariffDTO.class);
    }

    @Override
    public List<TariffDTO> getAllTariffs() {
        List<Tariff> allTariffInDb = tariffRepository.findAll();
        if(allTariffInDb.isEmpty()){
            throw new APIException("No Tariff details till now");
        }
        List<TariffDTO> allTariffsDTO =  allTariffInDb.stream()
                .map(tariff->modelMapper.map(tariff,TariffDTO.class)).toList();
        return allTariffsDTO;
    }

    @Override
    public TariffDTO putTariffDetails(Long tariffId, TariffDTO tariffDTO) {
        Optional<Tariff> existingTariffDetailsInDb = tariffRepository.findById(tariffId);
        if(existingTariffDetailsInDb.isEmpty()){
            logger.error("No tariff details existing with ID : "+ tariffId);
            throw new APIException("No tariff details existing with ID : "+ tariffId);
        }
        Tariff retrievedTariff = existingTariffDetailsInDb.get();
        retrievedTariff.setId(tariffId);
        retrievedTariff.setAmount(tariffDTO.getAmount());
        retrievedTariff.setDuration(tariffDTO.getDuration());
        tariffRepository.save(retrievedTariff);
        return modelMapper.map(retrievedTariff,TariffDTO.class);
    }

    @Override
    public String deleteTariffDetails( Double duration) {
        Optional<Tariff> existingTariffDetailsInDb = tariffRepository.findByDuration(duration);
        if(existingTariffDetailsInDb.isEmpty()){
            logger.error("No tariff details existing with ID : "+ duration);
            throw new APIException("No tariff details existing with ID : "+ duration);
        }
        Tariff removeTariff = existingTariffDetailsInDb.get();
        tariffRepository.delete(removeTariff);
        return "Tariff details deleted successfully for duration "+duration;
    }
}
