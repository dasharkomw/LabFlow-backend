# LabFlow: Laboratory Management

Full-stack web app to manage a medical laboratory: clients, samples, analysis types and the analyses performed on each sample.

## Tech stack
- **Backend:** Java, Spring Boot, Spring Data JPA, PostgreSQL, Lombok
- **Frontend:** Angular, TypeScript (in a separate repo)

## Features
- Full CRUD for clients, samples (echantillons), analysis types and analyses performed (realisers)
- Search by client name and by analysis type
- REST API with DTOs and relationships between entities

## Data model
`Client` 1 → N `Echantillon` N ← N `TypeAnalyse` (joined through `Realiser`, with a realisation date)

## Run it
1. Create a PostgreSQL database named `bloodapp`.
2. Set your database user and password in `src/main/resources/application.properties`.
3. Start the backend with `mvn spring-boot:run`. It runs on http://localhost:8080.

## Author
Omar Walaq, engineering student. Open to PFE internship opportunities.