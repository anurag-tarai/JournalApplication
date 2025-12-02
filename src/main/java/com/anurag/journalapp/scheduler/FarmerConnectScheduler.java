package com.anurag.journalapp.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class FarmerConnectScheduler {

    private final RestTemplate restTemplate = new RestTemplate();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String now() {
        return LocalDateTime.now().format(formatter);
    }

    // 🔸 DAYTIME → 5 AM–11:59 PM → Every 14 minutes
    @Scheduled(cron = "0 */14 5-23 * * *", zone = "Asia/Kolkata")
    public void callApiDayTime() {
        String url = "https://krushak-sanyog-backend.onrender.com/health-check";
        String response = restTemplate.getForObject(url, String.class);

        System.out.println("[" + now() + "] DAYTIME call → " + response);
    }

    // 🔸 NIGHTTIME → 12 AM–4:59 AM → Every 1 hour
    @Scheduled(cron = "0 0 0-4 * * *", zone = "Asia/Kolkata")
    public void callApiNightTime() {
        String url = "https://krushak-sanyog-backend.onrender.com/health-check";
        String response = restTemplate.getForObject(url, String.class);

        System.out.println("[" + now() + "] NIGHT call → " + response);
    }
}
