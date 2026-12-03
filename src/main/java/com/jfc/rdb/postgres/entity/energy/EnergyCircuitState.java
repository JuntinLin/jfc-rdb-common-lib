package com.jfc.rdb.postgres.entity.energy;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** P2 迴路層級 NILM 判定紀錄（規劃書P2驗收意見：無法個別區分機台時，迴路層級結果才是真正判定依據）。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "energy_circuit_state")
public class EnergyCircuitState {

    @EmbeddedId
    private EnergyCircuitStatePK id;

    @Column(name = "estimated_active_count")
    private Integer estimatedActiveCount;

    @Column(name = "confidence")
    private BigDecimal confidence;

    @Column(name = "note", length = 100)
    private String note;
}
