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

    @Column(name = "floor_area", length = 20)
    private String floorArea; // 辦公室/廠房一樓/廠房二樓/廠房三樓；依迴路邏輯供電樓層分類，null=不分攤(全廠總表或避免重複計算的子項)
}
