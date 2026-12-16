package com.jfc.rdb.hrm.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * 獎懲項目(EmployeeRewardsItem)：嘉獎/申誡/大功/大過等
 */
@Data
@Entity
@Table(name = "EmployeeRewardsItem")
public class EmployeeRewardsItem {
    @Id
    private UUID employeeRewardsItemId;

    @Column(name = "Name")
    private String name; // 項目名稱：嘉獎/申誡/大功/大過...

    @Column(name = "RewardsKindId")
    private String rewardsKindId; // 獎懲種類(CodeInfo.CodeInfoId)
}
