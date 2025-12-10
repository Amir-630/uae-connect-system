# UAE-Connect System 🇦🇪  
A Java-based console application designed to connect users with essential services, events, and opportunities across the UAE.  
The system focuses on clean Object-Oriented Design, robust validation, and a menu-driven user experience.

This project demonstrates:
- Java OOP principles (inheritance, polymorphism, encapsulation, abstraction)
- Layered system design (models → services → system controller)
- Input validation and exception handling
- Modular, maintainable architecture
- File persistence (if implemented)

---

## 🎯 System Overview

UAE-Connect System allows different types of users to interact with a centralized platform:

### 👤 Regular User
- Register and log in
- Browse available services or events
- View service details
- Search by category or location
- Express interest or request more information

### 🏢 Service Provider
- Add new services or events
- Update service details
- Remove outdated listings
- View all their listings

### 🛠 Administrator
- Manage users (activate/deactivate)
- Approve or remove service listings
- View full system activity summary

---

## 🧱 System Architecture (Java Console)

```text
UAE-Connect_System/
 └── src/
      ├── main/
      │    └── uae/connect/
      │          ├── Main.java
      │          ├── controllers/
      │          │      └── SystemController.java
      │          ├── models/
      │          │      ├── User.java
      │          │      ├── ServiceProvider.java
      │          │      ├── RegularUser.java
      │          │      ├── Admin.java
      │          │      ├── Service.java
      │          │      └── Event.java
      │          ├── services/
      │          │      ├── UserService.java
      │          │      ├── ServiceService.java
      │          │      └── ValidationService.java
      │          └── exceptions/
      │                 ├── InvalidInputException.java
      │                 └── EntityNotFoundException.java
      └── resources/ (optional for text files)
