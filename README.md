# Asset Recovery Management Portal

A **full-stack web application** designed to help users report, search, and recover lost items efficiently.
The system allows users to upload lost or found items, browse available items, and submit claims to recover their belongings.

This project demonstrates the integration of a **modern React frontend with a Spring Boot backend and PostgreSQL database** to build a scalable asset recovery platform.

---

## Project Overview

The **Asset Recovery Management Portal** simplifies the process of managing lost and found items. Users can:

* Register and log into the system
* Upload details of lost or found items
* Browse items uploaded by other users
* Submit claims for items
* Share success stories after recovering their belongings

The platform ensures that **only authenticated users can perform sensitive actions**, improving security and accountability.

---

## Key Features

### User Authentication

* User Registration
* Secure Login
* Session management using browser storage
* Protected routes for authorized users

### Item Management

* Upload lost or found items with descriptions
* Attach images to items
* Store item data in the database
* View detailed information about each item

### Search and Browse

* View list of uploaded items
* Browse available lost or found items
* View detailed item pages

### Claim System

* Users can submit claim requests for items
* Backend handles claim validation and processing

### Success Stories

* Users can share recovery experiences
* Displays real-world recovery cases

### Secure Access Control

* Only logged-in users can:

  * Upload items
  * Submit claims
  * Share success stories

---

## Tech Stack

### Frontend

* HTML
* CSS
* JavaScript
* React.js
* React Router
* Axios

### Backend

* Java
* Spring Boot
* REST APIs
* Maven

### Database

* PostgreSQL

### Tools & Development Environment

* Visual Studio Code
* Git
* GitHub
* Postman (API testing)

---

## Project Architecture

```
Frontend (React)
        |
        |  HTTP Requests (Axios)
        v
Backend (Spring Boot REST APIs)
        |
        |  Database Queries
        v
PostgreSQL Database
```

---

## Folder Structure

```
asset-recovery-portal
│
├── asset-portal (React Frontend)
│   ├── public
│   ├── src
│   │   ├── components
│   │   ├── pages
│   │   └── styles
│   └── package.json
│
└── demo (Spring Boot Backend)
    ├── src/main/java
    │   ├── controller
    │   ├── model
    │   ├── repository
    │   ├── dto
    │   └── config
    │
    ├── resources
    │   └── application.properties
    │
    └── pom.xml
```

---

## How to Run the Project

### 1. Clone the Repository

```
git clone https://github.com/srinidhi-01/asset-recovery.git
```

---

### 2. Run Backend (Spring Boot)

Navigate to the backend folder:

```
cd demo
```

Run the application:

```
mvn spring-boot:run
```

Backend will start at:

```
http://localhost:8081
```

---

### 3. Run Frontend (React)

Navigate to frontend folder:

```
cd asset-portal
```

Install dependencies:

```
npm install
```

Run the development server:

```
npm start
```

Frontend will run at:

```
http://localhost:3000
```

---

## Future Improvements

* Advanced search and filtering
* Email notifications for claims
* Admin dashboard for moderation
* Cloud image storage
* Deployment on cloud platforms

---

## Author

**Srinidhi Nayakwadi**

Aspiring **Full Stack Developer** passionate about building scalable web applications using modern technologies.

---

## License

This project is created for **learning and demonstration purposes**.
## Application Screenshots

### Home Page
![Home Page](screenshots/home.png)

### Login Page
![Login Page](screenshots/login.png)

### Register Page
![Register Page](screenshots/register.png)

### Upload Item
![Upload Item](screenshots/upload.png)

### Success Stories
![Success Stories](screenshots/success.png)

### PostgreSQL Database
![PostgreSQL](screenshots/pg4.png)

### pgAdmin Dashboard
![pgAdmin](screenshots/pg4-admin.png)
