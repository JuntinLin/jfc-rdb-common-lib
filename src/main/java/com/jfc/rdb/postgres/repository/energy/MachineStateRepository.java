package com.jfc.rdb.postgres.repository.energy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.MachineState;
import com.jfc.rdb.postgres.entity.energy.MachineStatePK;

@Repository
public interface MachineStateRepository extends JpaRepository<MachineState, MachineStatePK> {

    List<MachineState> findByIdMachineNoAndIdTsBetweenOrderByIdTs(String machineNo, LocalDateTime from, LocalDateTime to);

    Optional<MachineState> findFirstByIdMachineNoOrderByIdTsDesc(String machineNo);
}
