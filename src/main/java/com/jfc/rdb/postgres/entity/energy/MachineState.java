package com.jfc.rdb.postgres.entity.energy;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "machine_state")
public class MachineState {

    @EmbeddedId
    private MachineStatePK id;

    @Column(name = "state", length = 20)
    private String state; // RUN / STANDBY / OFF / UNDETERMINED

    @Column(name = "est_current")
    private BigDecimal estCurrent;

    @Column(name = "confidence")
    private BigDecimal confidence;
}
