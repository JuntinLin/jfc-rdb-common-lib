package com.jfc.rdb.postgres.repository.energy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergyDaily;
import com.jfc.rdb.postgres.entity.energy.EnergyDailyPK;

@Repository
public interface EnergyDailyRepository extends JpaRepository<EnergyDaily, EnergyDailyPK> {
}
