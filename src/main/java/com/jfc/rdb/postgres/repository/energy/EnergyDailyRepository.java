package com.jfc.rdb.postgres.repository.energy;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyDaily;
import com.jfc.rdb.postgres.entity.energy.EnergyDailyPK;

@Repository
public interface EnergyDailyRepository extends JpaRepository<EnergyDaily, EnergyDailyPK> {

    List<EnergyDaily> findByIdWorkDateBetween(LocalDate from, LocalDate to);

    List<EnergyDaily> findByIdCircuitIdInAndIdWorkDate(List<Integer> circuitIds, LocalDate workDate);
}
