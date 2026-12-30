# Contact Management App

A full-stack Contact Management Application built using **React.js, Java Spring Boot, Spring Data JPA, and MySQL**.

The application allows users to add, view, update, and delete contact information.

## Project Overview

The Contact Management App provides a simple interface to manage contact details.

Each contact contains:
- ID
- Name
- Email
- Phone Number

## Technologies Used

### Frontend
- React.js
- JavaScript
- HTML
- CSS
- Vite

### Backend
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven

### Database
- MySQL 8

### Development Tools
- Visual Studio Code
- MySQL Workbench
- npm
- Maven

## Features

- Add new contacts
- View all contacts
- Update existing contact details
- Delete contacts
- Delete confirmation message
- Store contact information in MySQL
- Responsive user interface
- Validation performed 
- Postman collection Included for APIs Testing

## Project Structure

```text
contactmanagement/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/contactmanagement/
│       │       ├── ContactmanagementApplication.java
│       │       ├── controller/
│       │       │   └── ContactController.java
│       │       ├── model/
│       │       │   └── Contact.java
│       │       └── repository/
│       │           └── ContactRepository.java
│       │
│       └── resources/
│           └── application.properties
│
├── frontend/
│   ├── src/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── index.css
│   │   └── main.jsx
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
├── pom.xml
└── mvnw.cmd
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE contact_management;
```

Create the contacts table:

```sql
USE contact_management;

CREATE TABLE contacts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    phone VARCHAR(20)
);
```

Configure the database connection in:

`src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/contact_management
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

## How to Run the Project

### Prerequisites

Make sure you have installed:
- Java JDK 21
- Node.js and npm
- MySQL Server
- Visual Studio Code

### Step 1: Start the Backend

Open the project folder in VS Code.

Open a terminal in the main `contactmanagement` folder and execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend URL:

```text
http://localhost:8080
```

### Step 2: Start the Frontend

Open a second terminal.

Navigate to the frontend folder:

```powershell
cd frontend
```

Install dependencies if you have not already installed them:

```powershell
npm install
```

Start the React development server:

```powershell
npm run dev
```

Frontend URL:

```text
http://localhost:5173
```

Open the frontend URL in your browser to use the application.

**Important:** Keep both the backend and frontend terminals running.

## REST API Endpoints

Base URL:

```text
http://localhost:8080/api/contacts
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/contacts` | Get all contacts |
| POST | `/api/contacts` | Add a new contact |
| PUT | `/api/contacts/{id}` | Update a contact |
| DELETE | `/api/contacts/{id}` | Delete a contact |

### Sample JSON

```json
{
  "name": "Rahul",
  "email": "rahul@example.com",
  "phone": "9876543210"
}
```

## Application Architecture

The application follows a three-layer architecture:

1. **Frontend:** React handles the user interface and user interactions.
2. **Backend:** Spring Boot handles REST API requests and application logic.
3. **Database:** MySQL stores contact information.

React communicates with Spring Boot through HTTP requests using JSON data. Spring Data JPA handles database operations.

## Learning Outcomes

Through this project, I learned:

- Building a React frontend.
- Creating REST APIs using Spring Boot.
- Implementing CRUD operations.
- Connecting Spring Boot with MySQL.
- Using Spring Data JPA and JpaRepository.
- Communicating between frontend and backend.
- Managing application state using React hooks.

## Future Improvements

- Add better form validation.
- Add search and filtering functionality.
- Improve exception handling.
- Add user authentication and authorization.
- Deploy the application.

---

**Project:** Contact Management App  
**Type:** Full-Stack Web Application  
**Frontend:** React.js  
**Backend:** Java Spring Boot  
**Database:** MySQL