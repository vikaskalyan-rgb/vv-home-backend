package com.vv.app.scheduler;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;

@Component
@EnableScheduling
public class KeepAliveScheduler {

    private static final Logger log = LoggerFactory.getLogger(KeepAliveScheduler.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Value("${server.port:8080}")
    private String port;

    // Ping DB every 3 minutes — keeps Neon connection alive
    @Scheduled(fixedRate = 180000)
    @Transactional
    public void keepDbAlive() {
        try {
            entityManager.createNativeQuery("SELECT 1").getSingleResult();
            log.debug("DB keep-alive ping OK at {}", LocalDateTime.now());
        } catch (Exception e) {
            log.warn("DB keep-alive ping failed: {}", e.getMessage());
        }
    }

    // Ping own health endpoint every 4 minutes — keeps Render awake
    @Scheduled(fixedRate = 240000, initialDelay = 60000)
    public void keepServerAlive() {
        try {
            String url = "http://localhost:" + port + "/api/health";
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            int code = conn.getResponseCode();
            conn.disconnect();
            log.debug("Server self-ping {} at {}", code, LocalDateTime.now());
        } catch (Exception e) {
            log.debug("Server self-ping skipped: {}", e.getMessage());
        }
    }
}