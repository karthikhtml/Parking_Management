package com.practice.parking.Respository;

import com.practice.parking.Entity.Tariff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TariffRepository extends JpaRepository<Tariff,Long> {
    Optional<Tariff> findByDuration(Double duration);
}
