# Resilient Workflow Decision System

## Overview

This project implements a configurable workflow decision engine capable of evaluating business rules, maintaining audit logs, and handling duplicate requests.

## Features

- REST API workflow processing
- Rule-based decision evaluation
- Idempotent request handling
- Explainable decision outputs
- Configurable rule definitions

## Tech Stack

- Java
- Spring Boot
- Maven

## Running the Project

Run the application using:

mvn spring-boot:run

Server runs on:

http://localhost:8080

## API Endpoint

POST /workflow/process

Example Request

{
"request_id": "123",
"credit_score": 720
}

Example Response

{
"status": "SUCCESS",
"decision": "APPROVED",
"rule_triggered": "credit_score > 700",
"timestamp": 171024000
}

## Configuration

Business rules are defined in:

src/main/resources/rules.json

Updating the rule file allows changes without modifying code.

## Testing

Test using Postman or curl.

Example:

curl -X POST http://localhost:8080/workflow/process \
-H "Content-Type: application/json" \
-d '{"request_id":"1","credit_score":720}'