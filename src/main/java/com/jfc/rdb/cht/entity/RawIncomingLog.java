package com.jfc.rdb.cht.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CHT.raw_incoming_logs — 智慧電錶 MQTT 原始封包（唯讀，禁止寫入／改結構）。
 * 見 docs/smart-factory/君帆智慧電錶MQTT原始資料查詢SOP.md 第 2 節。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "raw_incoming_logs")
public class RawIncomingLog {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "topic")
    private String topic;

    @Lob
    @Column(name = "payload")
    private String payload;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
