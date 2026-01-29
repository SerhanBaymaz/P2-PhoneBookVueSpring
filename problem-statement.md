# Phone Book Application - Project Specification

## Overview

You need to make the project 2 by using java microservice, spring boot as well on the top of asp.net. So, two versions.

**Project 2: React.js/Vue Frontend with ASP.NET Web Service Backend**

The candidate will develop a web application with a React.js/Vue (Vue is preferable) frontend and an ASP.NET Web Service backend. The application will have a left-side menu with two options:

- Entity Management
- Web Service Operations

Each section will allow the user to:

- Add a Record (Name, Surname, Age, Email, Phone number)
- Delete a Record (by Name or Mobile number)
- List Records
- Search Records (by Name, Mobile Number)

---

## Project Requirements

### Frontend (Vue.js)

- Implement web page to handle some tasks below
- We need to enter some information like name, surname, age, email and phone. It is like phone book application
- When clicking display buttons for Add Record, Delete Record, List Records, and Search Records
- Implement forms for adding, deleting, listing, and searching records based on the following information
- Ensure API requests are made using Axios or Fetch
- Display the retrieved data in a table format
- Use React Router or file-based routing for navigation between pages

### Backend (ASP.NET Web Service)

Develop a RESTful API using ASP.NET Core Web API. Implement the following endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/entity/add` | Adds a new record to the database |
| DELETE | `/api/entity/delete/{name}` | Deletes a record by name |
| GET | `/api/entity/list` | Retrieves all records |
| GET | `/api/entity/search/{name}` | Retrieves records by name |

**Technical Requirements:**

- Use PostgreSQL for database storage
- Use Entity Framework for ORM
- Implement proper error handling and logging

---

## Version 2: Java Spring Boot Backend

Additionally implement the same application using:

- **Java Microservice** architecture
- **Spring Boot** framework
- Same frontend (Vue.js) can be reused with different API endpoint configuration
