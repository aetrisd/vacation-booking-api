# Vacation Booking REST API

A Spring Boot REST API backend for a full-stack vacation booking application. Provides endpoints for browsing vacation packages, managing shopping carts, and processing checkout. Designed to integrate with a pre-built Angular frontend.

## Tech Stack

- Java 17
- Spring Boot 3.3.5
- Spring Data REST — automatic REST endpoint generation with HATEOAS
- Spring Data JPA / Hibernate
- MySQL 8
- Lombok
- Maven

## Features

- Auto-generated REST endpoints via Spring Data REST
- Full checkout flow: customer, cart, cart items, and order status tracking
- Six domain entities with proper JPA relationship mapping (OneToMany, ManyToOne, ManyToMany)
- UUID-based order tracking
- Auto-managed creation and update timestamps via Hibernate annotations
- CORS configured for Angular frontend integration
- Bootstrap data loader with sample customers and geographic divisions

## Domain Model

| Entity | Description |
|--------|-------------|
| `Vacation` | Travel packages with title, description, image, and price |
| `Excursion` | Activities and add-ons associated with vacations |
| `Cart` | Shopping cart per customer with order status |
| `CartItem` | Line items linking a cart to a vacation and excursions |
| `Customer` | Customer profile with address and phone |
| `Division` | Geographic regions used for customer addresses |

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8

## Database Setup

```sql
CREATE DATABASE `full-stack-ecommerce`;
CREATE USER 'ecommerceapp'@'localhost' IDENTIFIED BY 'ecommerceapp';
GRANT ALL PRIVILEGES ON `full-stack-ecommerce`.* TO 'ecommerceapp'@'localhost';
```

## Getting Started

```bash
./mvnw spring-boot:run
```

API runs at `http://localhost:8080/api`

## API Endpoints

Spring Data REST auto-generates endpoints for all entities. Key endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/vacations` | List all vacation packages |
| GET | `/api/vacations/{id}/excursions` | List excursions for a vacation |
| GET | `/api/customers` | List all customers |
| POST | `/api/carts` | Create a new cart |
| POST | `/api/checkout` | Process checkout |

## Project Structure

```
src/main/java/com/adepetris/vacationbooking/
├── entities/       # JPA entities
├── dao/            # Repository interfaces
├── controllers/    # Checkout controller
├── services/       # Checkout service, purchase data/response
└── config/         # REST and CORS configuration
```
