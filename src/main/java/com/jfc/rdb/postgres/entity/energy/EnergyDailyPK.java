package com.jfc.rdb.postgres.entity.energy;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnergyDailyPK implements Serializable {

    @Column(name = "circuit_id")
    private Integer circuitId;

    @Column(name = "work_date")
    private LocalDate workDate;
}
