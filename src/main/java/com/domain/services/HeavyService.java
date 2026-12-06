package com.domain.services;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service 
public class HeavyService {
    
    @Cacheable("data")
    public String getSomeData(){
        simulateHeavyProcessing();
        return "I get the data!!";
    }

    private void simulateHeavyProcessing(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
