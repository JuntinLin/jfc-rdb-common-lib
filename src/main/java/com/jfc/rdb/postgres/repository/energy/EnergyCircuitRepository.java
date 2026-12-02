package com.jfc.rdb.postgres.repository.energy;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyCircuit;

@Repository
public interface EnergyCircuitRepository extends JpaRepository<EnergyCircuit, Integer> {

    Optional<EnergyCircuit> findByDeviceUuidAndChannel(String deviceUuid, String channel);

    List<EnergyCircuit> findByPlantOrderBySeqNo(String plant);

    List<EnergyCircuit> findByCircuitCode(String circuitCode);
}
