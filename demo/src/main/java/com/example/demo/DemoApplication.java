package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        // Step 1: Generate Webhook
        String generateWebhookUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347"); // Change as needed
        requestBody.put("email", "john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

        System.out.println("Sending request to generate webhook...");
        ResponseEntity<Map> response = restTemplate.postForEntity(generateWebhookUrl, requestEntity, Map.class);

        if (response.getStatusCode() != HttpStatus.OK) {
            System.out.println("Failed to generate webhook. Status: " + response.getStatusCode());
            return;
        }

        Map<String, Object> responseBody = response.getBody();
        String webhookUrl = (String) responseBody.get("webhook");
        String accessToken = (String) responseBody.get("accessToken");

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        // Step 2: Determine assigned question type (odd/even)
        String regNo = requestBody.get("regNo");
        int lastDigit = Integer.parseInt(regNo.replaceAll("\\D", "").substring(regNo.replaceAll("\\D", "").length() - 1));
        boolean isOdd = lastDigit % 2 != 0;

        // Step 3: Solve the question (hardcoded for demo)
        String finalSqlQuery;
        if (isOdd) {
            finalSqlQuery = "SELECT name, age FROM employees WHERE department = 'Sales';"; // Odd question
        } else {
            finalSqlQuery = "SELECT * FROM orders WHERE total > 1000;"; // Even question example
        }

        System.out.println("Final SQL Query: " + finalSqlQuery);

        // Step 4: Submit the final SQL query to the webhook URL
        HttpHeaders submitHeaders = new HttpHeaders();
        submitHeaders.setContentType(MediaType.APPLICATION_JSON);
        submitHeaders.setBearerAuth(accessToken);

        Map<String, String> submitBody = new HashMap<>();
        submitBody.put("finalQuery", finalSqlQuery);

        HttpEntity<Map<String, String>> submitRequest = new HttpEntity<>(submitBody, submitHeaders);

        System.out.println("Sending webhook POST request...");
        try {
            ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, submitRequest, String.class);
            System.out.println("Webhook submission status: " + submitResponse.getStatusCode());
            System.out.println("Response body: " + submitResponse.getBody());
        } catch (Exception e) {
            System.out.println("Webhook submission failed: " + e.getMessage());
        }
    }
}
