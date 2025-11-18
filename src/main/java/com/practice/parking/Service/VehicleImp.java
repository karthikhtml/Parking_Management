package com.practice.parking.Service;

import com.practice.parking.PayLoad.TariffDTO;
import com.practice.parking.PayLoad.VehicleDTO;
import com.practice.parking.PayLoad.VehicleParkingDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface VehicleImp {
    VehicleDTO vehicleEntry(VehicleDTO vehicleDTO);
    VehicleParkingDTO vehicleDetails(String vehicleNumber);

    TariffDTO tariffEntry( TariffDTO tariffDTO);

    List<TariffDTO> getAllTariffs();

    TariffDTO putTariffDetails(Long tariffId, TariffDTO tariffDTO);

    String deleteTariffDetails( Double duration);
}
