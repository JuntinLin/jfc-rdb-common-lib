package com.jfc.rdb.postgres.repository.energy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.MachineDaily;
import com.jfc.rdb.postgres.entity.energy.MachineDailyPK;

@Repository
public interface MachineDailyRepository extends JpaRepository<MachineDaily, MachineDailyPK> {
}
