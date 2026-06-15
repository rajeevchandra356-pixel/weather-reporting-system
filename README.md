# WeatherPulse - Weather Reporting Management System

A full-stack weather app built with Spring Boot + React.js.

## Features
- Live weather for any city (OpenWeatherMap API)
- 7-day forecast with daily min/max/avg temperature
- Auto-refresh every 30 minutes via Spring @Scheduled cron
- JWT-based authentication & RBAC
- Favourite city management per user
- Custom weather alerts (temp/humidity/wind thresholds)
- Interactive charts using Recharts
- Responsive dark-themed UI

## Tech Stack
**Backend:** Java 17, Spring Boot 3.2, Spring Security, Hibernate ORM, MySQL  
**Frontend:** React.js 18, React Router v6, Recharts, Axios

## Quick Start

### Prerequisites
- Java 17+, Node.js 18+, MySQL 8+
- Free API key from https://openweathermap.org/api

### 1. Configure backend
Edit `backend/src/main/resources/application.properties`:
```
spring.datasource.password=YOUR_MYSQL_PASSWORD
weather.api.key=YOUR_OPENWEATHERMAP_API_KEY
```

### 2. Run backend
```bash
cd backend
mvn spring-boot:run
```
API runs at http://localhost:8080

### 3. Run frontend
```bash
cd frontend
npm install
npm start
```
App opens at http://localhost:3000

## API Endpoints

### Auth (public)
- POST /api/auth/register
- POST /api/auth/login

### Weather (public)
- GET /api/weather/current/{city}
- GET /api/weather/forecast/{city}
- GET /api/weather/history/{city}?hours=24

### User (requires JWT)
- GET/POST/DELETE /api/user/favorites/{city}
- GET/POST/DELETE /api/user/alerts

## Author
Rajeev Chandra Veenem | rajeevchandra559@gmail.com
