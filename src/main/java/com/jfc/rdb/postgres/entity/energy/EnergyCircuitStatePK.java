package com.jfc.rdb.postgres.entity.energy;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnergyCircuitStatePK implements Serializable {

    @Column(name = "circuit_id")
    private Integer circuitId;

    @Column(name = "ts")
    private LocalDateTime ts;
}
