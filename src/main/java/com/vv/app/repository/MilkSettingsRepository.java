package com.vv.app.repository;

import com.vv.app.model.MilkSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilkSettingsRepository extends JpaRepository<MilkSettings, Long> {}
