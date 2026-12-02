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
@Table(name = "energy_daily")
public class EnergyDaily {

    @EmbeddedId
    private EnergyDailyPK id;

    @Column(name = "kwh")
    private BigDecimal kwh;

    @Column(name = "peak_kw")
    private BigDecimal peakKw;

    @Column(name = "standby_kwh")
    private BigDecimal standbyKwh;
}
