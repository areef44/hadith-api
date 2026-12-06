package com.domain.monitoring;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component 
public class OtherService implements HealthIndicator {


    private boolean status = true;
    
    @Override
    public Health health() {
        if(isOtherServiceHealthGood()) {
            return Health.up().withDetail("Other Service", "Available").build();
        }
        return Health.down().withDetail("Other Service", "Not Available").build();
    }

    public boolean isOtherServiceHealthGood() {
        return status = !status ; 
    }
}
