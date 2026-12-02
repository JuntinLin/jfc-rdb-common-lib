package com.jfc.rdb.cht.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import com.jfc.rdb.cht.entity.RawIncomingLog;

/**
 * 唯讀！刻意只繼承 Spring Data 的 {@link Repository} 標記介面（非 JpaRepository），
 * 結構上就不會有 save()／deleteById() 等寫入方法可呼叫 — CHT 資料庫禁止寫入。
 * 查詢一律帶 id 範圍，避免全表掃描（見 docs/smart-factory SOP 第 5 節）。
 */
public interface RawIncomingLogRepository extends Repository<RawIncomingLog, Long> {

    List<RawIncomingLog> findByIdGreaterThanOrderByIdAsc(Long id, Pageable pageable);

    @Query("SELECT MAX(r.id) FROM RawIncomingLog r")
    Optional<Long> findMaxId();

    Optional<RawIncomingLog> findById(Long id);
}
