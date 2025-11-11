# Bajaj-Finserv-Health - Spring Boot Assignment

## Overview
This Spring Boot application automates the following workflow:

1. On startup, it sends a POST request to generate a webhook.
2. Based on the response, it solves a SQL problem and generates the final query.
3. Submits the final SQL query to the webhook URL using the provided JWT token.
4. Fully automated without requiring any controller or endpoint trigger.

## Features
- Startup-triggered webhook generation
- Dynamic SQL query handling based on registration number
- Webhook submission using JWT Authorization
- Packaged as a runnable JAR

## Setup & Run
1. Clone the repository:

```bash
git clone https://github.com/jithyavaishnavi/Bajaj-Finserv-Health.git
cd Bajaj-Finserv-Health
Build the JAR:

bash
Copy code
mvn clean package
Run the application:

bash
Copy code
java -jar target/demo-0.0.1-SNAPSHOT.jar
On startup, the app will automatically generate the webhook, solve the SQL, and attempt to submit it.
