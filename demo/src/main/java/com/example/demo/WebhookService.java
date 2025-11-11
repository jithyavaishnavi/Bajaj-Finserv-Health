package com.example.demo;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    public void submitFinalQuery(String webhookUrl, String accessToken, String finalQuery) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            // Correct Bearer token header
            headers.set("Authorization", "Bearer " + accessToken);

            Map<String, String> payload = new HashMap<>();
            payload.put("finalQuery", finalQuery);

            HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

            System.out.println("Sending webhook POST request...");
            System.out.println("Webhook URL: " + webhookUrl);
            System.out.println("Authorization: Bearer " + accessToken);
            System.out.println("Payload: " + payload);

            ResponseEntity<String> response = restTemplate.postForEntity(webhookUrl, request, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                System.out.println("Webhook submitted successfully: " + response.getBody());
            } else {
                System.err.println("Webhook submission failed: " + response.getStatusCode());
            }

        } catch (Exception e) {
            System.err.println("Webhook call failed: " + e.getMessage());
        }
    }
}
