# Hospital Management System

## Overview

Hospital Management System is a Spring Boot-based web application designed to manage hospital operations efficiently. The system provides modules for managing users, doctors, patients, appointments, medical records, and prescriptions.

## Features

### User Management

* Create, update, view, and delete users
* Role-based user management

### Doctor Management

* Register doctors
* Update doctor information
* View doctor details
* Delete doctors

### Patient Management

* Register patients
* Update patient information
* View patient details
* Delete patients

### Appointment Management

* Schedule appointments
* View appointments
* Update appointment status
* Cancel appointments

### Medical Records

* Store patient diagnoses
* Maintain visit history
* Track treatment notes

### Prescriptions

* Create prescriptions
* Manage medication information
* Track dosage and duration

## Technology Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Hibernate

### Database

* MySQL

### Frontend

* React

### Tools

* Maven
* Git
* GitHub
* Postman

## Database Design

Entities:

* User
* Doctor
* Patient
* Appointment
* MedicalRecord
* Prescription

Relationships:

* One Doctor can have many Appointments
* One Patient can have many Appointments
* One Medical Record can have many Prescriptions

## API Endpoints

### User

* POST /users
* GET /users
* GET /users/{id}
* PUT /users/{id}
* DELETE /users/{id}

### Doctor

* POST /doctors
* GET /doctors
* GET /doctors/{id}
* PUT /doctors/{id}
* DELETE /doctors/{id}

### Patient

* POST /patients
* GET /patients
* GET /patients/{id}
* PUT /patients/{id}
* DELETE /patients/{id}

## Setup Instructions

1. Clone the repository
2. Create a MySQL database named hospital_db
3. Configure application.properties
4. Run the Spring Boot application
5. Access the API using Postman or the React frontend

## Future Improvements

* JWT Authentication
* Role-Based Authorization
* Appointment Conflict Validation
* Reporting Dashboard
* Email Notifications

## Author

Farhan Ahmed
