# Restful Booker – API Test Automation Framework

A Java-based API automation framework developed using REST Assured, TestNG, Maven, and Allure Reporting to automate and validate RESTful Booker API functionalities.

## 🚀 Project Overview

This project focuses on automating REST API testing for the [Restful Booker](https://restful-booker.herokuapp.com/) application.

The framework follows a reusable architecture with centralized authentication, request specifications, API clients, and automated test scenarios.

It covers end-to-end API workflows, including booking creation, retrieval, updates, partial updates, and deletion.

## 🛠️ Technology Stack

- Java 21
- REST Assured
- TestNG
- Maven
- Allure Reporting
- JSON
- Git & GitHub
- Jenkins

## ✨ Key Features

- Reusable API automation framework.
- Centralized authentication token generation and reuse.
- Reusable request and response specifications.
- Complete CRUD operation testing.
- Positive and negative API test scenarios.
- JSON request and response validation.
- Data-driven testing.
- Maven-based test execution.
- Jenkins CI/CD integration.
- Allure reporting integration.

## 🏗️ Project Architecture

The framework follows a reusable architecture separating authentication, API clients, test classes, and configuration management.

![Project Structure](screenshots/01-project-structure.png)

## 🔐 Authentication and API Client

Implemented centralized authentication to generate an authorization token and reuse it across authenticated API requests.

Reusable API client components maintain consistent request configurations and reduce code duplication.

![Authentication and API Client](screenshots/02-authentication-api-client.png)

## 🧪 API Test Scenarios

The framework covers the following booking API operations:

| HTTP Method | Operation | Description |
|---|---|---|
| POST | Create Booking | Creates a new booking |
| GET | Get Booking | Retrieves booking details |
| PUT | Update Booking | Updates complete booking information |
| PATCH | Partial Update | Updates selected booking fields |
| DELETE | Delete Booking | Deletes an existing booking |

Additional scenarios include negative testing and response validation.

![API Test Scenarios](screenshots/03-crud-test-scenarios(POST-GET).png)

## 📊 Allure Test Execution Report

Allure reporting is integrated to provide visibility into API test execution, including test status, execution details, and failure information.

![Allure Report](screenshots/04-allure-report.png)

## ⚙️ Jenkins CI/CD Integration

Integrated Jenkins with the API automation framework to execute Maven-based API tests through a CI/CD pipeline.

The pipeline includes:

1. Source code checkout from GitHub.
2. Environment and dependency setup.
3. Maven-based API test execution.
4. Test result generation and build status monitoring.

![Jenkins Pipeline Execution and Stage-wise Build Status](screenshots/05-Jenkins-CICD-Pipeline.png)

## ▶️ How to Execute the Tests

### Prerequisites

- Java JDK 21
- Maven
- IntelliJ IDEA
- Git

### Clone Repository

```bash
git clone https://github.com/Ashwini15-BM/API-Testing-restful-Booker-.git
```

### Navigate to Project

```bash
cd API-Testing-restful-Booker-
```

### Execute API Tests

```bash
mvn clean test
```

### Generate Allure Report

```bash
mvn io.qameta.allure:allure-maven:2.15.0:serve
```

## 🎯 Project Objective

To demonstrate practical experience in Java API automation, REST Assured framework development, authentication handling, CRUD operations, negative testing, response validation, reporting, and CI/CD integration using Jenkins.

## 👩‍💻 Author

**Ashwini B M**

[GitHub Profile](https://github.com/Ashwini15-BM)

[Project Repository](https://github.com/Ashwini15-BM/API-Testing-restful-Booker-)
