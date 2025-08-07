package com.example.demo.ScheduledTasks;

import com.example.demo.Services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ScheduledService {

    private final CustomerService customerService;
    @Scheduled(fixedRate = 5000)
    public void scheduledTask() {
        Map<String,Object> mp = new HashMap<>(
                Map.of(
                        "id", 1,
                        "firstName","Mohammad",
                        "lastName", "Mohammad",
                        "age", 15,
                        "phoneNumber", 111111
                )
        );
        customerService.addCustomer(mp);
    }
}
