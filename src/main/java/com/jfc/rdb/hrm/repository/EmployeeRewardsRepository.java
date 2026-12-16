package com.jfc.rdb.hrm.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.hrm.entity.EmployeeRewards;

@Repository
public interface EmployeeRewardsRepository extends JpaRepository<EmployeeRewards, UUID> {

    /**
     * 查詢某員工在期間內（以生效日InureDate為準）的獎懲紀錄，供員工績效表自動帶入參考
     */
    @Query("SELECT r FROM EmployeeRewards r WHERE r.employeeId = :employeeId " +
           "AND r.inureDate BETWEEN :start AND :end ORDER BY r.inureDate")
    List<EmployeeRewards> findByEmployeeIdAndInureDateBetween(
            @Param("employeeId") UUID employeeId,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);
}
