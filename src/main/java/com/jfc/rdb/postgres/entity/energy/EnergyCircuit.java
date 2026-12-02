package com.jfc.rdb.postgres.entity.energy;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "energy_circuit")
public class EnergyCircuit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "circuit_id")
    private Integer circuitId;

    @Column(name = "plant", length = 10)
    private String plant;

    @Column(name = "seq_no")
    private Integer seqNo;

    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "location", length = 30)
    private String location;

    @Column(name = "panel", length = 20)
    private String panel;

    @Column(name = "circuit_code", length = 20)
    private String circuitCode;

    @Column(name = "device_uuid", length = 40, nullable = false)
    private String deviceUuid;

    @Column(name = "channel", length = 5)
    private String channel;

    @Column(name = "meter_model", length = 40)
    private String meterModel;

    @Column(name = "sensor_note", length = 30)
    private String sensorNote;

    @Column(name = "parent_id")
    private Integer parentId;

    @Column(name = "is_total")
    private Boolean isTotal;
}
