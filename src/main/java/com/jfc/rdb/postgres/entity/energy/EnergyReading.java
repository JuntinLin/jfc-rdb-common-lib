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
@Table(name = "energy_reading")
public class EnergyReading {

    @EmbeddedId
    private EnergyReadingPK id;

    @Column(name = "avg_voltage")
    private BigDecimal avgVoltage;

    @Column(name = "avg_current")
    private BigDecimal avgCurrent;

    @Column(name = "i_r")
    private BigDecimal iR;

    @Column(name = "i_s")
    private BigDecimal iS;

    @Column(name = "i_t")
    private BigDecimal iT;

    @Column(name = "kw")
    private BigDecimal kw;

    @Column(name = "kvar")
    private BigDecimal kvar;

    @Column(name = "pf")
    private BigDecimal pf;

    @Column(name = "kwh_total")
    private BigDecimal kwhTotal;
}
