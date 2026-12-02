package com.jfc.rdb.postgres.repository.energy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.MachineState;
import com.jfc.rdb.postgres.entity.energy.MachineStatePK;

@Repository
public interface MachineStateRepository extends JpaRepository<MachineState, MachineStatePK> {
}
