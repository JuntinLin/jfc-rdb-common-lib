package com.jfc.rdb.postgres.entity.energy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "machine")
public class Machine {

    @Id
    @Column(name = "machine_no", length = 20)
    private String machineNo;

    @Column(name = "model", length = 50)
    private String model;

    @Column(name = "controller", length = 40)
    private String controller;

    @Column(name = "machine_type", length = 20)
    private String machineType;

    @Column(name = "rated_current", length = 20)
    private String ratedCurrent;

    @Column(name = "cabinet_code", length = 20)
    private String cabinetCode;

    @Column(name = "circuit_id")
    private Integer circuitId;

    @Column(name = "workstation_id", length = 20)
    private String workstationId;

    @Column(name = "group_name", length = 20)
    private String groupName;

    @Column(name = "is_new")
    private Boolean isNew;
}
