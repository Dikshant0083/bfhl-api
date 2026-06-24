# BFHL API - Chitkara Challenge

## Overview
REST API built with Spring Boot that processes an array and returns categorized data including numbers, alphabets, and special characters.

## API Endpoint
- **POST** `/bfhl`
- **GET** `/bfhl` (returns operation code "200")

## Features
- Categorizes input data into even numbers, odd numbers, alphabets (uppercase), and special characters
- Calculates sum of all numbers
- Generates concatenated string of alphabets in reverse order with alternating caps
- Returns user_id in format: `john_doe_ddmmyyyy`
- Includes comprehensive test cases

## Tech Stack
- Java 21
- Spring Boot 4.1.0
- Maven
- Lombok

## Project Structure
```
bfhl/
├── src/main/java/com/chitkara/bfhl/
│   ├── BfhlApplication.java
│   ├── controller/
│   │   └── BfhlController.java
│   ├── dto/
│   │   ├── RequestDto.java
│   │   └── ResponseDto.java
│   └── service/
│       ├── BfhlService.java
│       └── impl/
│           └── BfhlServiceImpl.java
└── src/test/java/com/chitkara/bfhl/
    └── BfhlServiceTest.java
```

## Running Locally
```bash
mvn spring-boot:run
```
API will be available at `http://localhost:8080/bfhl`

## Build
```bash
mvn clean package
```

## Test
```bash
mvn test
```

## Example Request
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

## Example Response
```json
{
  "is_success": true,
  "user_id": "john_doe_24062026",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Hosting Instructions

### Option 1: Railway
1. Create a Railway account at https://railway.app
2. Install Railway CLI: `npm install -g @railway/cli`
3. Login: `railway login`
4. Initialize project: `railway init`
5. Deploy: `railway up`
6. Railway will automatically detect the Java application and deploy it
7. Get your API URL from Railway dashboard

### Option 2: Render
1. Create a Render account at https://render.com
2. Create a new Web Service
3. Connect your GitHub repository
4. Configure:
   - Build Command: `mvn clean package -DskipTests`
   - Start Command: `java -jar target/bfhl-0.0.1-SNAPSHOT.jar`
5. Deploy

### Option 3: Heroku
1. Install Heroku CLI
2. Login: `heroku login`
3. Create app: `heroku create your-app-name`
4. Deploy: `git push heroku main`
5. Scale dyno: `heroku ps:scale web=1`

## Important Notes
- The API endpoint will be: `https://your-hosted-url/bfhl`
- Make sure to submit the full URL with `/bfhl` path in the submission form
- The application uses port 8080 by default (configurable in application.properties)
