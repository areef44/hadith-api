package com.domain.monitoring;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component 
public class DatabaseService implements HealthIndicator {
    
    @Override 
    public Health health() {
        if(isDatabaseHealthGood()) {
            return Health.up().withDetail("Database Service", "Available").build();
        }
        return Health.down().withDetail("Database Service", "Not Available").build();
    }

    public boolean isDatabaseHealthGood() {
        return true; 
    }
}
