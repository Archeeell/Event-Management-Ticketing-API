# 🎟️ Event Management & Ticketing API

> A Java-based REST API for managing events, venues, users, tickets, refunds, and sales reports — built with a lightweight custom HTTP server and SQLite.

![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SQLite](https://img.shields.io/badge/Database-SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![REST API](https://img.shields.io/badge/API-REST-009688?style=for-the-badge)
![Postman](https://img.shields.io/badge/Tested%20with-Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

## 📌 Overview

**Event Management & Ticketing API** is a backend application developed in Java for managing an event and ticketing ecosystem.

The application provides REST-style endpoints for users, venues, events, tickets, refunds, and sales reporting. Instead of relying on a framework such as Spring Boot, the project implements its own lightweight HTTP server and routing layer using Java's built-in `HttpServer`.

The project was developed as an Object-Oriented Programming application and emphasizes clean separation between HTTP handling, business logic, data access, domain models, and database operations.

## ✨ Key Features

- 👤 User management
- 🏢 Venue management
- 🎤 Event management
- 🎫 Ticket purchasing and management
- 💸 Ticket refund processing
- 📊 Event price summaries
- 📈 Sales reports by event
- 🗄️ SQLite database integration
- 🧩 Layered backend architecture
- 🚦 Custom HTTP routing with path parameters
- ⚠️ Custom exception handling
- 🧪 API testing with Postman

## 🏗️ Architecture

The application follows a layered architecture:

```text
HTTP Request
     │
     ▼
┌─────────────────────┐
│ Custom HTTP Server  │
│ & Routing Layer     │
└─────────┬───────────┘
          ▼
┌─────────────────────┐
│      Handler        │
│ HTTP Request Logic  │
└─────────┬───────────┘
          ▼
┌─────────────────────┐
│      Service        │
│   Business Logic    │
└─────────┬───────────┘
          ▼
┌─────────────────────┐
│    Repository       │
│    Data Access      │
└─────────┬───────────┘
          ▼
┌─────────────────────┐
│       SQLite        │
│      Database       │
└─────────────────────┘
```

This separation makes the application easier to understand, maintain, and extend.

## 🧠 OOP Design

The project applies several core OOP concepts:

### Abstraction

`Event` is defined as an abstract class with a common structure and an abstract `calculateTicketPrice()` method.

### Inheritance

Different event types can extend the base `Event` model, such as:

- `Concert`
- `Seminar`
- `SportMatch`

### Polymorphism

Each concrete event type can provide its own ticket-price calculation while being treated as an `Event`.

### Encapsulation

Model classes encapsulate their attributes and expose controlled access through getters and setters.

### Interface

`Refundable` provides a contract for refund-related behavior.

## 📋 API Endpoints

Base URL:

```text
http://localhost:8080
```

### 👤 User Management

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create a new user |
| PUT | `/api/users/{id}` | Update user |

### 🏢 Venue Management

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/venues` | Get all venues |
| GET | `/api/venues/{id}` | Get venue by ID |
| POST | `/api/venues` | Create a new venue |
| PUT | `/api/venues/{id}` | Update venue |

### 🎤 Event Management

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events` | Get all events |
| GET | `/api/events/{id}` | Get event by ID |
| GET | `/api/events/price-summary` | Get event ticket-price summary |
| POST | `/api/events` | Create a new event |
| PUT | `/api/events/{id}` | Update event |

### 🎫 Ticket Management

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tickets` | Get all tickets |
| GET | `/api/tickets/{id}` | Get ticket by ID |
| POST | `/api/tickets` | Purchase a ticket |
| PUT | `/api/tickets/{id}/refund` | Process a ticket refund |

### 📊 Reports

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/reports/sales?eventId={id}` | Get sales report for an event |

## 📂 Project Structure

```text
tugas2-oop-d-kelompok4/
├── lib/
│   ├── jackson-annotations-2.13.3.jar
│   ├── jackson-core-2.13.3.jar
│   ├── jackson-databind-2.13.3.jar
│   └── sqlite-jdbc-3.49.1.0.jar
│
├── postman/
│   ├── collections/
│   └── globals/
│
├── src/
│   ├── database/
│   │   └── DatabaseManager.java
│   │
│   ├── exception/
│   │   ├── EventNotFoundException.java
│   │   ├── RefundNotAllowedException.java
│   │   └── TicketSoldOutException.java
│   │
│   ├── handler/
│   │   ├── EventHandler.java
│   │   ├── TicketHandler.java
│   │   ├── UserHandler.java
│   │   └── VenueHandler.java
│   │
│   ├── model/
│   │   ├── Concert.java
│   │   ├── Event.java
│   │   ├── Refundable.java
│   │   ├── Seminar.java
│   │   ├── SportMatch.java
│   │   ├── Ticket.java
│   │   ├── User.java
│   │   └── Venue.java
│   │
│   ├── repository/
│   │   ├── EventRepository.java
│   │   ├── TicketRepository.java
│   │   ├── UserRepository.java
│   │   └── VenueRepository.java
│   │
│   ├── server/
│   │   ├── Request.java
│   │   ├── Response.java
│   │   ├── RouteHandler.java
│   │   └── Server.java
│   │
│   ├── service/
│   │   ├── EventService.java
│   │   ├── TicketService.java
│   │   ├── UserService.java
│   │   └── VenueService.java
│   │
│   └── App.java
│
├── database.db
├── README.md
└── tugas2-oop-d-kelompok4.iml
```

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java 11** | Application development |
| **Java HttpServer** | Lightweight HTTP server and request handling |
| **SQLite** | Relational database |
| **SQLite JDBC** | Java-to-SQLite connectivity |
| **Jackson** | JSON serialization/deserialization |
| **Postman** | API testing |
| **IntelliJ IDEA** | Development environment |

## 🚀 Getting Started

### 1. Prerequisites

Install:

- JDK 11
- IntelliJ IDEA (recommended)
- Postman for API testing

Verify Java:

```bash
java -version
javac -version
```

### 2. Run with IntelliJ IDEA

1. Open the repository in IntelliJ IDEA.
2. Set the Project SDK to **JDK 11**.
3. Open `src/App.java`.
4. Run the `main()` method.
5. The server should start on port `8080`.

Expected server address:

```text
http://localhost:8080
```

### 3. Run from Terminal

From the `src/` directory:

**Windows:**

```bash
javac -cp ".;../lib/*" App.java server/*.java database/*.java
java -cp ".;../lib/*" App
```

**Linux/macOS:**

```bash
javac -cp ".:../lib/*" App.java server/*.java database/*.java
java -cp ".:../lib/*" App
```

## 🧪 Testing with Postman

The repository includes Postman resources for testing the API.

A typical request flow is:

```text
Create User
    ↓
Create Venue
    ↓
Create Event
    ↓
Purchase Ticket
    ↓
View Ticket
    ↓
Generate Sales Report
```

The project also covers refund handling and event price summaries.

## ⚠️ Error Handling

The application uses custom exceptions to represent business-level errors, including:

- `EventNotFoundException` — event cannot be found.
- `RefundNotAllowedException` — refund operation violates the application's rules.
- `TicketSoldOutException` — ticket availability has been exhausted.

The custom server also distinguishes common HTTP outcomes such as `404 Not Found`, `405 Method Not Allowed`, and `500 Internal Server Error`.

## 💡 Technical Highlight: Custom Routing

One of the interesting parts of this project is the custom routing mechanism implemented in `Server.java`.

It supports route registration for different HTTP methods and parameterized paths such as:

```text
/api/events/{id}
/api/tickets/{id}/refund
```

The server matches the incoming HTTP method and path to the appropriate handler without using a full web framework.

> **Note:** Specific routes should be registered before parameterized routes when paths can overlap. For example, `/api/events/price-summary` should be matched before `/api/events/{id}`.

## 📚 What This Project Demonstrates

This project demonstrates practical experience with:

- REST-style API design
- Java OOP
- Abstraction, inheritance, and polymorphism
- Layered architecture
- Repository and service separation
- SQLite database integration
- JSON request/response handling
- HTTP routing
- Custom exception handling
- API testing with Postman

## 🔮 Possible Improvements

Potential future improvements include:

- 🔐 Authentication and authorization
- 📄 OpenAPI/Swagger documentation
- 🧪 Automated unit and integration tests
- 🐳 Docker support
- ⚙️ Environment-based configuration
- 📦 Dependency management with Maven/Gradle
- 🔄 Pagination and filtering
- 📝 Centralized API error-response format
- 🌐 Deployment to a cloud server

## 👥 Team

| Member | Responsibility |
|---|---|
| **Archellyno** | Database, Model, Exception, `App.java`, Postman Collection |
| **Christopher** | Event Repository, Service & Handler |
| **Ananta** | Ticket Repository, Service & Handler |
| **Michell** | User Repository, Service & Handler |
| **Refika** | Venue Repository, Service & Handler |

## 👨‍💻 Author

**Archellyno**  
Information Technology Student — Universitas Udayana

---

⭐ Built as an Object-Oriented Programming project to explore backend development, REST APIs, database integration, and software architecture with Java.