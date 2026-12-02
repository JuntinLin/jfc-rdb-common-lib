package com.jfc.rdb.postgres.repository.energy;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyAlert;

@Repository
public interface EnergyAlertRepository extends JpaRepository<EnergyAlert, UUID> {
}
