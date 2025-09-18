# Polyglot Blog (Spring Boot + React + MySQL)

## Run with Docker
```bash
docker compose up --build
```
- Backend: http://localhost:8081 (Swagger UI at `/swagger-ui/index.html`)
- Web: http://localhost:5175

## Features
- Posts with language tag (en/hi/te as examples)
- React UI for creating and listing posts

## Local Dev
- Start MySQL (or use docker `db`)
- Backend: `cd backend && mvn spring-boot:run`
- Web: `cd web && npm i && npm run dev`
