package com.jfc.rdb.tiptop.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.tiptop.entity.OhcFile;
import com.jfc.rdb.tiptop.entity.OhfFile;
import com.jfc.rdb.tiptop.entity.OhfFilePK;

@Repository
public interface OhfRepository extends JpaRepository<OhfFile, OhfFilePK> {
	/**
     * 根據客訴單號查詢所有經手人員記錄
     * @param ohf01 客訴單號
     * @return 經手人員記錄列表
     */
	@Query("SELECT o FROM OhfFile o WHERE o.id.ohf01 = :ohf01")
    List<OhfFile> findByOhf01(@Param("ohf01") String ohf01);
	/**
     * 根據客訴單號和類別查詢
     * @param ohf01 客訴單號
     * @param ohf02 類別 (0-5) ohf02	varchar2(1)	類別	類別0.客訴原因1.調查結果2.處理對策及改善對策3.審核4.核決5.結案註記
     * @return 經手人員記錄
     */
	@Query("SELECT o FROM OhfFile o WHERE o.id.ohf01 = :ohf01 AND o.id.ohf02 = :ohf02")
    List<OhfFile> findByOhf01AndOhf02(@Param("ohf01") String ohf01, @Param("ohf02") String ohf02);

	/**
     * 依「責任人」查該員工於期間內(依客訴日期ohc02)名下的客訴單。
     * <p><b>2026-12-19 修正</b>：責任人欄位是 {@code ohf06}，不是 ohf03(主辦人員，恆填，只是案件承辦人非歸責對象)；
     * 且責任欄位(ohf05 責任單位/ohf06 責任人/ohf07 責任類型)只在 {@code ohf02='1'}（調查結果）那筆資料有值，
     * 查詢必加此條件——見同倉庫 {@code ComplaintAnalysisService} 的javadoc，該服務已用JdbcTemplate直查Oracle
     * 驗證過這個對應，並指出近3年443件客訴僅106件(約24%)登記責任人，其餘空白；查無資料是常態，不是bug。
     * @param empNo 責任人工號(對應form.empNo)
     */
	@Query("SELECT DISTINCT f.ohcFile FROM OhfFile f WHERE f.id.ohf02 = '1' AND f.ohf06 = :empNo AND f.ohcFile.ohc02 BETWEEN :start AND :end")
    List<OhcFile> findComplaintsByResponsiblePerson(@Param("empNo") String empNo,
            @Param("start") Date start, @Param("end") Date end);
}
