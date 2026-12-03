package com.jfc.rdb.postgres.repository.energy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyCircuitState;
import com.jfc.rdb.postgres.entity.energy.EnergyCircuitStatePK;

@Repository
public interface EnergyCircuitStateRepository extends JpaRepository<EnergyCircuitState, EnergyCircuitStatePK> {

    List<EnergyCircuitState> findByIdCircuitIdAndIdTsBetweenOrderByIdTs(
            Integer circuitId, LocalDateTime from, LocalDateTime to);

    Optional<EnergyCircuitState> findFirstByIdCircuitIdOrderByIdTsDesc(Integer circuitId);
}
