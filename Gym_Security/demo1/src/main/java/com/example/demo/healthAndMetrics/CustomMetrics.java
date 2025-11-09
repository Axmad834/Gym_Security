package com.example.demo.healthAndMetrics;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class CustomMetrics {

    private final MeterRegistry meterRegistry;
    private int loginAttempts = 0;

    public CustomMetrics(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
        // Регистрируем счётчик
        meterRegistry.gauge("app_login_attempts", this, CustomMetrics::getLoginAttempts);
    }

    public void incrementLoginAttempts() {
        loginAttempts++;
    }

    public int getLoginAttempts() {
        return loginAttempts;
    }
}