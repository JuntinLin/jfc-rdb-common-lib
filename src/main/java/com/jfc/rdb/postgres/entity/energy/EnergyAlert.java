package com.jfc.rdb.postgres.entity.energy;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "energy_alert")
public class EnergyAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "alert_id")
    private UUID alertId;

    @Column(name = "circuit_id")
    private Integer circuitId;

    @Column(name = "machine_no", length = 20)
    private String machineNo;

    @Column(name = "alert_type", length = 20)
    private String alertType;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    @Column(name = "avg_kw")
    private BigDecimal avgKw;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "handled_by", length = 20)
    private String handledBy;

    @Column(name = "note")
    private String note;
}
