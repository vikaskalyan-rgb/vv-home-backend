package com.vv.app.repository;
import com.vv.app.model.MaidSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface MaidSettingsRepository extends JpaRepository<MaidSettings, Long> {}
