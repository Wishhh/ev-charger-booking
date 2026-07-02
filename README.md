# EV Charger Booking System ⚡

A modern web application built with Spring Boot that allows users to find and book Electric Vehicle (EV) chargers. It features an Admin Dashboard for managing stations, chargers, and reservations, as well as a Customer portal for exploring available stations and making bookings.

## 🚀 Features

- **Role-Based Access Control:** Secure authentication using Spring Security with `ADMIN` and `CUSTOMER` roles.
- **Admin Dashboard:**
  - Create, read, update, and delete (CRUD) EV Charging Stations.
  - Manage individual Chargers associated with stations, including setting hourly prices.
  - View and manage user reservations (Confirm, Cancel, Pending).
- **Customer Portal:**
  - Browse available stations and view their chargers.
  - Book a charger by specifying start and end times.
  - View booking history and status.
- **Dynamic Pricing:** Automatically calculates the total price of a reservation based on duration and the charger's hourly rate.
- **Premium UI:** A beautifully styled, modern user interface utilizing Vanilla CSS, glassmorphism effects, deep gradients, and responsive layouts.
- **Database Seeding:** Automatically populates the database with default admin/customer accounts and sample stations/chargers on startup.

## 🛠️ Technology Stack

- **Backend:** Java 21, Spring Boot
- **Database:** PostgreSQL
- **ORM / Data Access:** Spring Data JPA, Hibernate
- **Security:** Spring Security
- **Frontend / Templating:** Thymeleaf, Vanilla CSS, HTML5

## ⚙️ Getting Started

### Prerequisites

- Java 21 or higher
- PostgreSQL server running locally
- Maven

### Database Setup

1. Open PostgreSQL and create a database named `ev_booking`.
2. The application is configured to connect to PostgreSQL on `localhost:5432` with username `postgres` and password `root`. 
*(Note: If your local setup uses different credentials, update the `src/main/resources/application.properties` file).*

### Running the Application

1. Clone this repository.
2. Navigate to the project root directory.
3. Start the application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

4. The application will start on port `8080`.
5. Access the application in your browser at `http://localhost:8080/`.

### Default Accounts

The database seeder automatically creates the following accounts:

- **Admin Account:**
  - Username: `admin`
  - Password: `password`
- **Customer Account:**
  - Username: `customer`
  - Password: `password`

## 📂 Project Structure

- `controller/`: Spring MVC controllers handling HTTP requests for views and logic.
- `service/`: Business logic layer (User, Station, Charger, Reservation management).
- `repository/`: Spring Data JPA interfaces for database access.
- `entity/`: JPA entities representing database tables.
- `config/`: Configuration files, including Spring Security config and the Database Seeder.
- `resources/templates/`: Thymeleaf HTML views.
- `resources/static/css/`: Global stylesheets containing the custom glassmorphism design.
