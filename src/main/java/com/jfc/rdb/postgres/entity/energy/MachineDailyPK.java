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
public class MachineDailyPK implements Serializable {

    @Column(name = "machine_no")
    private String machineNo;

    @Column(name = "work_date")
    private LocalDate workDate;
}
