package com.jfc.rdb.postgres.repository.energy;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyAlert;

@Repository
public interface EnergyAlertRepository extends JpaRepository<EnergyAlert, UUID> {

    List<EnergyAlert> findByStatus(String status);

    Optional<EnergyAlert> findFirstByCircuitIdAndAlertTypeAndStatus(Integer circuitId, String alertType, String status);

    Optional<EnergyAlert> findFirstByCircuitIdIsNullAndAlertTypeAndStatus(String alertType, String status);
}
