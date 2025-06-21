# 🚀 J2EE-Transaction

## 📝 Overview

J2EE-Transaction is a simple Java EE project demonstrating transaction management using JTA (Java Transaction API) and EJB. The application showcases how to register and manage user data within a transactional context, ensuring data consistency and integrity in enterprise applications. It is designed as a starting point for understanding how transactions work in Java EE environments, particularly with EJBs and JPA.

---

## 📽️ Demo Video
[![J2EE-Transaction Project Demo](https://github.com/chamikathereal/J2EE-Transaction/blob/main/J2EE-Transaction.png)](https://youtu.be/10kPuKnPhDc)

---

## 📦 Project Structure

```
J2EE-Transaction/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── lk/
│   │   │       └── jiat/
│   │   │           └── ee/
│   │   │               └── jta/
│   │   │                   ├── ejb/
│   │   │                   │   ├── local/
│   │   │                   │   │   └── UserBean.java
│   │   │                   │   └── UserBeanImpl.java
│   │   │                   ├── entity/
│   │   │                   │   └── User.java
│   │   │                   └── servlet/
│   │   │                       └── Home.java
│   │   ├── resources/
│   │   │   └── META-INF/
│   │   │       └── persistence.xml
│   │   └── webapp/
│   │       └── index.jsp
├── pom.xml
└── ...
```

---

## 🧩 Module Descriptions

- **ejb/local/UserBean.java**  
  Local EJB interface defining methods for user login and registration.

- **ejb/UserBeanImpl.java**  
  Stateless EJB implementing business logic for user registration and login, managing transactions with JPA and Hibernate.

- **entity/User.java**  
  JPA entity representing the user table with fields for id, name, email, password, and contact.

- **servlet/Home.java**  
  Servlet demonstrating how to invoke EJB methods and trigger user registration within a transaction.

- **resources/META-INF/persistence.xml**  
  JPA configuration file specifying the persistence unit, data source, and Hibernate properties.

- **webapp/index.jsp**  
  Simple JSP page with a form to trigger user registration through the servlet.

---

## ⚙️ How It Works

1. The user accesses the web interface and submits the registration form.
2. The servlet (`Home.java`) handles the request and calls the `register` method of the EJB.
3. The EJB (`UserBeanImpl.java`) creates a new `User` entity and persists it within a transactional context managed by the application server.
4. All database operations are wrapped in a transaction; if any error occurs, changes are rolled back to ensure data integrity.

---

## 🛠️ Technologies Used

- Java 11
- Jakarta EE 10 (EJB, JPA)
- Hibernate ORM
- MySQL (as the database)
- Maven (for build and dependency management)

---

## 🚀 Getting Started

1. Clone the repository.
2. Configure your database connection in `persistence.xml`.
3. Build the project using Maven.
4. Deploy the WAR file to a Java EE-compatible application server.
5. Access the application in your browser and test user registration.

---

## 📚 Learning Points

- How to use EJBs for business logic and transaction management.
- Defining and mapping JPA entities.
- Managing persistence and transactions with JTA in Java EE.
- Integrating servlets, EJBs, and JSPs in a simple web application.

---

## 🧑‍💻 Author

Chamika Gayashan  
Undergraduate Software Engineer | Sri Lanka  
Linkedin: @chamikathereal  
Current date: Friday, June 13, 2025, 3:52 AM +0530
