CampusConnect – Smart Campus Management & Student Collaboration Platform

 1. Project Overview

CampusConnect is a web-based Smart Campus Management and Student Collaboration Platform developed using Java Full Stack technologies.

The main objective of this project is to provide a common platform for students and administrators to manage academic and campus-related activities efficiently.

Students can register, log in, view their profiles, and access their dashboard. Administrators can manage assignments, college events, and study resources through a separate Admin Dashboard.

 2. Problem Statement

In many colleges, students receive academic information through different communication channels. Managing assignments, event details, and study materials separately can be time-consuming and inconvenient.

CampusConnect aims to solve this problem by providing a centralized platform where students can access academic information and administrators can manage campus activities in one place.

 3. Objectives

- To develop a centralized campus management platform.
- To provide secure student registration and login.
- To display student academic and profile information.
- To allow administrators to manage assignments and events.
- To provide a platform for sharing study resources.
- To simplify communication and campus activity management.

 4. Features

Student Module
- Student Registration
- Student Login
- Password Hashing using BCrypt
- Student Dashboard
- Student Profile Management
- Display of Student Name, Email, Department and Semester

Admin Module
- Admin Login (Demo Authentication)
- Admin Dashboard
- Add and Delete Assignments
- Add and Delete College Events
- Add and Delete Study Resources
- View Total Registered Students


 5. Project Architecture
    
1. Frontend Layer: HTML, CSS and JavaScript are used to create interactive user interfaces.
2. Backend Layer: Java Spring Boot handles business logic and REST API requests.
3. Database Layer: MySQL stores student registration information.

Application Workflow

User → Frontend → REST API → Spring Boot Backend → MySQL Database

6. Project Folder Structure

```text
CampusConnect/
│
├── frontend/
│   ├── index.html
│   ├── login.html
│   ├── register.html
│   ├── student-dashboard.html
│   ├── admin-dashboard.html
│   │
│   ├── css/
│   │   ├── style.css
│   │   ├── login.css
│   │   └── dashboard.css
│   │
│   ├── js/
│   │   ├── main.js
│   │   ├── auth.js
│   │   ├── dashboard.js
│   │   └── admin-dashboard.js
│   │
│   └── assets/
│       └── images/
│
└── backend/
    └── src/
        └── main/
            ├── java/
            │   └── com/campusconnect/
            │       ├── config/
            │       ├── controller/
            │       ├── entity/
            │       └── repository/
            │
            └── resources/
                └── application.properties


7. Future Enhancements

- Secure Admin Authentication
- Role-Based Access Control
- MySQL Integration for Assignments and Events
- Assignment Submission System
- Online Event Registration
- Real-Time Notifications
- Student Communication Module
- Study Material Upload and Download



**Developed by:** Payal Patil

**Project:** CampusConnect – Smart Campus Management & Student Collaboration Platform
