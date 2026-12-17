# APTOS – Student Skill Exchange Platform

**APTOS** is a Java-based Student Skill Exchange Platform that enables students to exchange skills, share knowledge, and collaborate through a credit-based system.

The platform allows students to offer skills, request help from other students, manage credits, and track their skill-exchange activities.

## Key Features

- **Student Management:** Register, view, search, update, and manage student profiles.
- **Skill Management:** Add and manage skills offered by students.
- **Skill Exchange:** Request and manage skill-exchange activities.
- **Credit Management:** Maintain student credit balances through a credit-based exchange system.
- **Credit Balance Validation:** Validate available credits before processing transactions.
- **Credit Transaction History:** Maintain a record of credit transactions for transparency and tracking.
- **Student Analytics:** Generate student-related statistics and insights based on platform activity.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| SQL | Database operations |
| VS Code | Development environment |
| Git & GitHub | Version control |

## Project Architecture

The project follows a modular structure to separate application logic and database operations.

- **Main:** Handles application execution and menu navigation.
- **DAO (Data Access Object):** Handles database operations using JDBC.
- **Model:** Represents application entities and data.
- **Database:** Stores student information, skills, exchanges, and credit transactions.

## Database

APTOS uses MySQL as its relational database.

JDBC is used to establish database connectivity and execute SQL queries.

Database operations include:
- INSERT – Adding records.
- SELECT – Retrieving records.
- UPDATE – Modifying records.
- DELETE – Removing records.

## Getting Started

### Prerequisites

- Java JDK 17 or later
- MySQL Server 8.0 or later
- MySQL JDBC Driver
- VS Code or any Java-compatible IDE

### Installation

1. Clone the repository:

   ```bash
   git clone <repository-url>
   ```

2. Open the project directory.

3. Create the required MySQL database.

4. Import or execute the project SQL schema.

5. Configure the database connection details in the JDBC connection class.

6. Ensure the MySQL Connector/J driver is added to the project classpath.

7. Compile and run the Main class.

## Learning Outcomes

This project demonstrates practical implementation of:

- Object-Oriented Programming (OOP)
- Java Collections Framework
- JDBC and MySQL integration
- CRUD operations
- Modular programming using DAO architecture
- Exception handling
- Data validation
- Database-driven application development

## Future Enhancements

- Improved user interface.
- Advanced student activity analytics.
- Enhanced skill-matching functionality.
- Additional reporting features.

## Contributors

Developed as a collaborative academic project by:

- Navreet Gill
- Abhishek
- Sanchit
- Harry

## Project Purpose

APTOS was developed as an academic project to demonstrate how Java programming and relational database concepts can be combined to build a practical, database-driven application.

---

**APTOS – Learn, Share, Exchange.**
