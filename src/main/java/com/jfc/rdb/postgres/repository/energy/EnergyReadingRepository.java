package com.jfc.rdb.postgres.repository.energy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyReading;
import com.jfc.rdb.postgres.entity.energy.EnergyReadingPK;

@Repository
public interface EnergyReadingRepository extends JpaRepository<EnergyReading, EnergyReadingPK> {

    List<EnergyReading> findByIdCircuitIdAndIdTsBetweenOrderByIdTs(
            Integer circuitId, LocalDateTime from, LocalDateTime to);

    List<EnergyReading> findByIdCircuitIdAndIdTsAfterOrderByIdTsAsc(Integer circuitId, LocalDateTime ts);

    Optional<EnergyReading> findFirstByIdCircuitIdOrderByIdTsDesc(Integer circuitId);
}
