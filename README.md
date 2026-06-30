# Backend Assessment Submission

## Repository Structure

```
2303031240547
│
├── logging-middleware
├── vehicle-scheduler-be
├── screenshots
└── README.md
```

---

# Question 1 - Logging Middleware

## Overview

A reusable logging middleware has been implemented to communicate with the evaluation server's Log API.

The middleware supports:

- Authentication using Bearer Token
- Sending logs to the protected Log API
- Reusable logging function
- Logging integration across the application

## Features

- User Authentication
- Log API Integration
- Reusable Logging Service
- REST API using Spring Boot
- JSON Request/Response handling

---

# Question 2 - Vehicle Scheduler

## Overview

The Vehicle Scheduler fetches vehicle maintenance tasks and depot information from the evaluation server and determines the optimal maintenance schedule.

## Solution

The scheduling logic is implemented using the **0/1 Knapsack Algorithm**.

The algorithm selects the combination of vehicle maintenance tasks that:

- Maximizes total impact score
- Does not exceed the available mechanic hours

## Features

- Authentication with Evaluation API
- Depot API Integration
- Vehicle API Integration
- Logging Middleware Integration
- Optimal Vehicle Scheduling
- REST API implementation

---

# Technologies Used

- Java 21
- Spring Boot 3
- Maven
- Spring Web
- Lombok
- RestTemplate
- Postman

---

# Project Structure

```
logging-middleware
│
├── controller
├── service
├── dto
├── config
└── auth

vehicle-scheduler-be
│
├── controller
├── service
├── client
├── dto
├── algorithm
├── config
└── exception
```

---

# API Testing

The APIs were tested using Postman.

The submitted screenshots include:

- Request Body
- Response
- Response Time

---

# Screenshots

Screenshots are available in the **screenshots/** folder.
