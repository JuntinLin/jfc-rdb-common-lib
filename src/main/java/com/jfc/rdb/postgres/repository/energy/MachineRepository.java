package com.jfc.rdb.postgres.repository.energy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.Machine;

@Repository
public interface MachineRepository extends JpaRepository<Machine, String> {

    List<Machine> findByCircuitId(Integer circuitId);
}
