package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("DemoApplication is running!");

        // 1️⃣ Generate Webhook
        String webhookGenerationUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347");
        requestBody.put("email", "john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(webhookGenerationUrl, requestEntity, Map.class);

        Map<String, String> body = response.getBody();
        if (body == null || !body.containsKey("webhook") || !body.containsKey("accessToken")) {
            System.err.println("Failed to get webhook or token.");
            return;
        }

        String webhookUrl = body.get("webhook");
        String accessToken = body.get("accessToken");

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        // 2️⃣ Determine Question Type (Odd/Even)
        String regNo = "REG12347";
        int lastDigit = Character.getNumericValue(regNo.charAt(regNo.length() - 1));
        String questionType = (lastDigit % 2 == 0) ? "Even Question" : "Odd Question";
        System.out.println("Assigned question type: " + questionType);

        // 3️⃣ Solve SQL (placeholder logic)
        String finalSQLQuery = "SELECT * FROM users;";
        System.out.println("Final SQL Query: " + finalSQLQuery);

        // 4️⃣ Submit SQL to Webhook
        try {
            HttpHeaders submitHeaders = new HttpHeaders();
            submitHeaders.setContentType(MediaType.APPLICATION_JSON);

            // ⚡ HealthRx requires raw token (no 'Bearer')
            submitHeaders.set("Authorization", accessToken);

            Map<String, String> submitBody = new HashMap<>();
            submitBody.put("finalQuery", finalSQLQuery);

            HttpEntity<Map<String, String>> submitRequest = new HttpEntity<>(submitBody, submitHeaders);

            ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, submitRequest, String.class);
            System.out.println("Webhook submission response: " + submitResponse.getStatusCode());
            System.out.println("Response body: " + submitResponse.getBody());
        } catch (Exception e) {
            System.err.println("Webhook call failed: " + e.getMessage());
        }
    }
}
