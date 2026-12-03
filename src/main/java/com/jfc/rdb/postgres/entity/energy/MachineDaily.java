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
@Table(name = "machine_daily")
public class MachineDaily {

    @EmbeddedId
    private MachineDailyPK id;

    @Column(name = "run_min")
    private Integer runMin;

    @Column(name = "standby_min")
    private Integer standbyMin;

    @Column(name = "off_min")
    private Integer offMin;

    @Column(name = "shift_min")
    private Integer shiftMin;

    @Column(name = "utilization")
    private BigDecimal utilization;

    @Column(name = "undetermined_min")
    private Integer undeterminedMin; // 信心度<0.7或「未判定」的分鐘數，不計入稼動率
}
