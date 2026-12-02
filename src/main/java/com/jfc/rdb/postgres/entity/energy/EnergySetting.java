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
@Table(name = "energy_setting")
public class EnergySetting {

    @Id
    @Column(name = "key", length = 40)
    private String key;

    @Column(name = "value", length = 100)
    private String value;
}
