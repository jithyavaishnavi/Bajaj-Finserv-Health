package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public void executeWorkflow() {
        // 1. Generate webhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347");
        requestBody.put("email", "john@example.com");

        ResponseEntity<Map> response = restTemplate.postForEntity(url, requestBody, Map.class);

        String webhookUrl = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        // 2. Decide which SQL to solve
        String regNo = "REG12347";
        int lastDigit = Integer.parseInt(regNo.substring(regNo.length() - 1));
        String sqlQuery = (lastDigit % 2 == 0) ? solveQuestion2() : solveQuestion1();

        // 3. Submit final query
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken);

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", sqlQuery);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> result = restTemplate.postForEntity(webhookUrl, entity, String.class);
        System.out.println("Submission response: " + result.getBody());
    }

    private String solveQuestion1() {
        return "SELECT ... FROM ..."; // Replace with your SQL for Question 1
    }

    private String solveQuestion2() {
        return "SELECT ... FROM ..."; // Replace with your SQL for Question 2
    }
}
