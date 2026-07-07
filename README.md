# Spring Async - Sakura CardCaptor API

A modern Spring Boot example that demonstrates how to perform asynchronous REST calls and aggregate results efficiently using Java's CompletableFuture.

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-%23C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/-Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

Spring Async is a small but practical sample application designed to showcase non-blocking communication with an external REST service. It focuses on the core idea of parallel
execution, where multiple requests are dispatched concurrently and their results are combined into a single response.

## 📦 Why this Project Exists

- It provides a clear example of asynchronous processing in a Spring Boot application.
- It demonstrates how to improve responsiveness by executing multiple external requests in parallel.
- It offers a simple REST interface that is easy to run, explore and extend.

## 🎯 Key Features

- Asynchronous service orchestration with CompletableFuture.
- Parallel REST calls to the Sakura CardCaptor API.
- A RESTful endpoint for retrieving card data by identifier.
- Configurable async execution and REST template settings.
- Swagger documentation through Springdoc OpenAPI.

## 📂 Project Structure

The codebase is organized into a small set of functional layers that make the flow easy to follow:

- Controllers for exposing the REST API.
- Services for coordinating the async workflow.
- Configuration classes for async execution and HTTP client setup.

## 🚀 Getting Started

### Prerequisites

- Java 21+.
- Maven 3.9.3+.

### Configuration

Application settings such as server port, timeout values and async executor properties are defined in the application configuration file.

### Build the Application

```bash
mvn clean package
```

### Run the Application

You can start the application with Maven:

```bash
mvn spring-boot:run
```

Or run the packaged JAR directly:

```bash
java -jar target/spring-async-1.0.0.jar
```

Once the application is running, you can inspect the API at:

- http://localhost:8080/sakura/api/swagger-ui/index.html

## 📚 API Reference

### `POST /sakura/api/v1/cards`

Retrieves a list of Sakura CardCaptor cards whose identifiers are included in the request body.

#### Request Body

- `ids` (array of strings, required): The identifiers of the cards to retrieve.

Example body:

```json
[
    "605657360292c80004437d59",
    "605654aa0292c80004437d4d",
    "605652670292c80004437d40"
]
```

#### Response

- `200 OK`: Returns a JSON array of card objects.

Example response:

```json
[
    {
        "id": "605657360292c80004437d59",
        "name": "The Nothing",
        "imageUrl": "https://i.imgur.com/9Y3E6tF.jpg"
    }
]
```

#### Usage Example

```bash
curl -X POST "http://localhost:8080/sakura/api/v1/cards" \
  -H "accept: application/json" \
  -H "Content-Type: application/json" \
  -d '["605657360292c80004437d59"]'
```

## 🏷️ Credits

This project uses data from the Sakura CardCaptor API exposed by [mensonones](https://github.com/mensonones) at https://github.com/mensonones/sakura-card-captor-api.

## 👨‍💻 Author

Ángel Gamaza - angel.gamaza@gmail.com
