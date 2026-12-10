# ✈️ Airline Management System

A console-based **Airline Management System** developed using **Java, Hibernate ORM, Maven, and MySQL**. The application is designed to manage airline-related operations using object-relational mapping and a structured database architecture.

The project demonstrates practical implementation of Java OOP concepts, Hibernate ORM, JPA annotations, entity relationships, transaction management, and database operations.

---

## 📌 Table of Contents

- [Project Overview](#-project-overview)
- [Objectives](#-project-objectives)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Architecture](#-project-architecture)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [Hibernate Concepts Implemented](#-hibernate-concepts-implemented)
- [Prerequisites](#-prerequisites)
- [Installation and Setup](#-installation-and-setup)
- [Database Configuration](#-database-configuration)
- [How to Run](#-how-to-run)
- [Learning Outcomes](#-learning-outcomes)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)

---

## 📖 Project Overview

The Airline Management System is a Java-based application developed to manage different entities and operations associated with an airline.

The application uses Hibernate ORM to establish communication between Java objects and relational database tables. Instead of manually writing SQL queries for every database operation, Hibernate handles object-relational mapping and database interactions.

The project follows a layered architecture to separate entity classes, database operations, utility configurations, and application execution.

---

## 🎯 Project Objectives

- Understand and implement Hibernate ORM with Java.
- Perform database operations using Hibernate.
- Establish relationships between multiple entities.
- Implement entity mappings using JPA annotations.
- Understand primary key generation strategies.
- Manage database transactions.
- Organize application code using a layered architecture.
- Understand how Java objects are mapped to relational database tables.

---

## 🚀 Features

The system is designed around the following functional areas:

- **User Management:** Manage user-related information.
- **Passenger Management:** Store and manage passenger details.
- **Airport Management:** Maintain airport information using airport codes.
- **Aircraft Management:** Manage aircraft details and capacity.
- **Flight Management:** Maintain flight-related information.
- **Booking Management:** Manage passenger flight bookings.
- **Seat Management:** Maintain seat-related information.
- **Ticket Management:** Handle ticket information.
- **Payment Management:** Maintain payment-related records.
- **Payment Types:** Support separate UPI and card payment entities.
- **Add-on Management:** Maintain additional flight services.
- **Location Management:** Maintain location-related information.

*Note: The availability of each operation depends on the DAO and service methods implemented in the current project.*

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Hibernate ORM 6.6 | Object-relational mapping |
| Jakarta Persistence (JPA) | Entity mapping and persistence annotations |
| MySQL | Relational database |
| Maven | Dependency management and build automation |
| IntelliJ IDEA | Development environment |
| JDBC | Database connectivity through Hibernate |

---

## 🏗️ Project Architecture

The application follows a layered architecture.

```text
             Main Application
                    |
                    v
               Service Layer
                    |
                    v
                 DAO Layer
                    |
                    v
              Hibernate ORM
                    |
                    v
                MySQL DB
```

### Layer Responsibilities

**1. Entity Layer**

Contains Java classes representing database entities.

Examples:
- User
- Passenger
- Airport
- Aircraft
- Flight
- Booking
- Payment
- Ticket
- Seat

**2. DAO Layer (Data Access Object)**

Responsible for database operations such as:

- Insert records
- Fetch records
- Update records
- Delete records

**3. Service Layer**

Contains business logic and coordinates operations between the main application and DAO layer.

**4. Utility Layer**

Responsible for Hibernate configuration and SessionFactory management.

**5. Main Layer**

Contains the application entry point and console-based interaction.

---

## 📂 Project Structure

```text
AirlineManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ankur/
│   │   │       ├── Entity/
│   │   │       ├── DAO/
│   │   │       ├── Service/
│   │   │       ├── Util/
│   │   │       └── Main/
│   │   │
│   │   └── resources/
│   │       └── hibernate.cfg.xml
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🗄️ Database Design

The application uses MySQL as its relational database.

**Database Name:** `airline_db`

### Main Entities

| Entity | Description |
|---|---|
| User | Stores user information |
| Passenger | Stores passenger details |
| Airport | Stores airport information |
| Aircraft | Stores aircraft details |
| Flight | Stores flight information |
| Booking | Stores booking records |
| Seat | Stores seat information |
| Ticket | Stores ticket details |
| Payment | Stores payment information |
| CardPayment | Stores card payment details |
| UpiPayment | Stores UPI payment details |
| AddOn | Stores additional services |
| Location | Stores location information |

Hibernate creates and manages database tables based on entity mappings and the configured schema-generation strategy.

---

## 🔗 Hibernate Concepts Implemented

This project provides practical exposure to the following Hibernate and JPA concepts:

### 1. Entity Mapping
- `@Entity`
- `@Table`
- `@Id`
- `@Column`

### 2. Primary Key Generation
- `@GeneratedValue`
- `GenerationType.IDENTITY`
- `GenerationType.SEQUENCE`
- `GenerationType.AUTO`

### 3. Relationship Mapping
- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`

### 4. Join Mapping
- `@JoinColumn`
- `@JoinTable`
- `mappedBy`

### 5. Other Persistence Concepts
- `@Enumerated`
- `@EmbeddedId`
- `@Embeddable`
- Cascade operations
- Fetch types (LAZY and EAGER)
- Entity lifecycle
- Session management
- Transaction management
- CRUD operations

*These concepts are listed as the project's Hibernate learning and implementation areas. Retain only those actually implemented in your final code.*

---

## ⚙️ Prerequisites

Make sure the following software is installed:

- Java JDK 21 or later
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench (optional)
- Apache Maven

---

## 📥 Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/AirlineManagementSystem.git
```

### Step 2: Open the Project

1. Open IntelliJ IDEA.
2. Select **File → Open**.
3. Choose the cloned project folder.
4. Wait for Maven to download the dependencies.

### Step 3: Create the MySQL Database

Open MySQL Workbench or the MySQL command line and execute:

```sql
CREATE DATABASE airline_db;
```

### Step 4: Configure Database Connectivity

Configure the Hibernate database connection using your local MySQL credentials.

Update the connection properties in `hibernate.cfg.xml` or your programmatic Hibernate configuration.

Required settings:

- Database: `airline_db`
- Driver: `com.mysql.cj.jdbc.Driver`
- URL: `jdbc:mysql://localhost:3306/airline_db`
- Username: Your MySQL username
- Password: Your MySQL password

Do not commit actual database credentials to GitHub.

### Step 5: Build the Project

Open the IntelliJ terminal and run:

```bash
mvn clean install
```

---

## ▶️ How to Run

1. Open the project in IntelliJ IDEA.
2. Verify the JDK configuration.
3. Verify the MySQL database connection.
4. Open the main application class.
5. Run the `main()` method.

The application will execute its console-based operations.

---

## 📚 Learning Outcomes

Through this project, I gained practical experience in:

- Applying object-oriented programming principles in Java.
- Implementing Hibernate ORM in a Maven project.
- Mapping Java entity classes to relational database tables.
- Implementing entity relationships and foreign-key mappings.
- Performing database CRUD operations.
- Managing Hibernate sessions and transactions.
- Understanding persistence contexts and entity lifecycle.
- Working with MySQL through Hibernate.

---

## 🔮 Future Enhancements

- Develop a REST API using Spring Boot.
- Implement user authentication and role-based authorization.
- Integrate a graphical user interface.
- Add flight search and booking workflows.
- Implement real-time seat availability.
- Integrate an online payment gateway.
- Add automated unit and integration testing.

---

## 👨‍💻 Author

**Ankur Mishra**

MCA Graduate | Java Backend Developer

**Technical Interests:** Java, Hibernate, Spring Boot, REST APIs, Microservices, SQL and Backend Development.

- GitHub: https://github.com/YOUR_USERNAME
- LinkedIn: https://www.linkedin.com/in/YOUR_LINKEDIN_USERNAME/

---

⭐ If you find this project useful, feel free to explore the repository and share your feedback.
