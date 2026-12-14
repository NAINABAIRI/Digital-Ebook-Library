# 📚 Digital E-Book Library Management System

A Java Full Stack project for building a digital platform to manage, organize, and access e-books.

## 📌 Project Overview

The **Digital E-Book Library Management System** aims to provide a centralized platform where users can explore and manage digital books.

The backend is being developed using Java, Spring Boot, and MongoDB, following a layered architecture to maintain clean, modular, and maintainable code.

The project is currently under development.

## 🎯 Objectives

- Build a centralized digital book management platform.
- Develop REST APIs using Spring Boot.
- Integrate MongoDB for data storage.
- Follow layered architecture and backend development best practices.
- Develop a responsive frontend using React.
- Implement secure authentication and authorization.

## 🛠️ Technology Stack

### Backend

- Java 21
- Spring Boot 4.0.10
- Spring WebMVC
- Spring Data MongoDB
- Spring Security
- Jakarta Validation
- Lombok
- Maven

### Database

- MongoDB

### Frontend (Planned)

- React.js
- HTML5
- CSS3
- JavaScript

### Development Tools

- Visual Studio Code
- Postman
- Git
- GitHub

## 🏗️ Project Architecture

The backend follows a layered architecture:

```text
Client
  |
  v
Controller Layer
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
MongoDB Database
```

### Backend Package Structure

```text
com.ebooklibrary.ebook_library
│
├── config
│   └── SecurityConfig.java
│
├── controller
│   ├── BookController.java
│   └── HealthController.java
│
├── dto
│
├── exception
│   └── GlobalExceptionHandler.java
│
├── model
│   └── Book.java
│
├── repository
│   └── BookRepository.java
│
├── service
│   └── BookService.java
│
└── EbookLibraryApplication.java
```

## ✅ Current Implementation

- Spring Boot application setup.
- MongoDB connection configuration.
- Book model and repository.
- Book service layer.
- Book REST controller.
- Backend health-check endpoint.
- Global exception handling structure.
- Initial REST API testing using Postman.
- Git and GitHub repository setup.

## 🚀 Planned Features

### Reader Features

- User registration and login.
- Browse and search books.
- Filter books by category and author.
- View book details.
- Read or download e-books.
- Add books to favourites.
- Track reading history.
- Rate and review books.

### Admin Features

- Admin authentication.
- Upload books and PDF files.
- Add and manage book categories.
- Update and delete book information.
- Manage the digital book collection.

### Frontend Development

- Responsive React application.
- Login and registration pages.
- Book listing and details pages.
- Search and filtering interface.
- Admin dashboard.

## ⚙️ Local Setup

### Prerequisites

Install the following:

- Java Development Kit (JDK) 21
- Apache Maven
- MongoDB
- Visual Studio Code (or another Java IDE)
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/NAINABAIRI/Digital-Ebook-Library.git
```

### 2. Navigate to the Backend

```bash
cd Digital-Ebook-Library/backend/ebook-library
```

### 3. Configure MongoDB

Make sure MongoDB is running locally.

Configure the MongoDB connection in:

```text
src/main/resources/application.properties
```

Use your local database configuration.

### 4. Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, if Maven is installed:

```bash
mvn spring-boot:run
```

The backend is configured to run on:

```text
http://localhost:8080
```

## 🧪 API Testing

Postman is used for testing backend REST APIs.

The project includes a health-check endpoint to verify that the backend application is running.

## 📂 Repository Structure

```text
Digital-Ebook-Library/
│
├── backend/
│   └── ebook-library/
│
├── frontend/
│
├── docs/
│
├── .github/
│
├── .gitignore
│
└── README.md
```

## 🔮 Future Improvements

- Complete React frontend integration.
- Implement JWT-based authentication.
- Add role-based access control.
- Implement PDF upload and download functionality.
- Add automated unit and integration tests.
- Improve API documentation.
- Deploy the application.

## 👩‍💻 Developer

**Naina Bairi**

- GitHub: [NAINABAIRI](https://github.com/NAINABAIRI)

---

⭐ This project is actively under development. More features and improvements will be added as development progresses.
