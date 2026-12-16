package com.jfc.rdb.hrm.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * 員工獎懲紀錄(EmployeeRewards)，供員工績效表 rewardPenaltyAdj 自動帶入參考
 */
@Data
@Entity
@Table(name = "EmployeeRewards")
public class EmployeeRewards {
    @Id
    private UUID employeeRewardsId;

    @Column(name = "EmployeeId")
    private UUID employeeId;

    @ManyToOne
    @JoinColumn(name = "EmployeeRewardsItemId", insertable = false, updatable = false)
    private EmployeeRewardsItem rewardsItem;

    @Column(name = "EmployeeRewardsItemId")
    private UUID employeeRewardsItemId;

    @Column(name = "Times")
    private Integer times;

    @Column(name = "RecordDate")
    private LocalDate recordDate; // 記錄日期

    @Column(name = "InureDate")
    private LocalDate inureDate; // 生效日期

    @Column(name = "IsSalary")
    private Boolean isSalary;
}
