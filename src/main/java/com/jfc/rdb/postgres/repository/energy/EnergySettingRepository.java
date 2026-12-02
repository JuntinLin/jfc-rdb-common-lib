package com.jfc.rdb.postgres.repository.energy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jfc.rdb.postgres.entity.energy.EnergySetting;

@Repository
public interface EnergySettingRepository extends JpaRepository<EnergySetting, String> {
}
