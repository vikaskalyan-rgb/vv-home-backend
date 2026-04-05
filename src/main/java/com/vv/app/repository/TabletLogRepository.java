package com.vv.app.repository;

import com.vv.app.model.TabletLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TabletLogRepository extends JpaRepository<TabletLog, Long> {
    List<TabletLog> findAllByOrderByStartDateDesc();
    List<TabletLog> findByStatusOrderByStartDateDesc(String status);
}