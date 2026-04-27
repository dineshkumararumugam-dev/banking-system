# banking-system
🏦 Banking System – Spring Boot REST API
Online Banking System using Spring Boot REST APIs

A backend banking application that simulates real-world banking operations such as user management, 
account operations, and money transactions using Spring Boot and MySQL.

🚀 Key Highlights
🔐 User registration & login system
🏦 Account creation and management
💰 Deposit, withdraw, and balance check
🔄 Money transfer between accounts
📊 Transaction history tracking
⚠️ Global exception handling
🧾 RESTful API design
🗄️ MySQL database integration


🛠️ Tech Stack
Java 21
Spring Boot
Spring Data JPA (Hibernate)
MySQL
Maven
REST API
Postman


🏗️ Architecture
Controller → Service → Repository → Database
Controller → Handles API requests
Service → Business logic
Repository → Database operations



📦 Modules
👤 User Module
Register User
Login User
Get All Users
Get User by ID
Update User
Delete User


🏦 Account Module
Create Account
Get All Accounts
Deposit Money
Withdraw Money
Check Balance
Update Account
Delete Account

💸 Transaction Module
Transfer Money
View Transaction History
Delete Transaction


Delete Transaction
🔗 API Endpoints
Auth APIs
POST   /auth/register
POST   /auth/login
GET    /auth/users
GET    /auth/user/{id}
PUT    /auth/update/{id}
DELETE /auth/delete/{id}


Account APIs
POST   /account/create
GET    /account/all
POST   /account/deposit
POST   /account/withdraw
GET    /account/balance/{accountNumber}
PUT    /account/update/{id}
DELETE /account/delete/{id}


Transaction APIs
POST   /transaction/transfer
GET    /transaction/history/{accountNumber}
DELETE /transaction/delete/{id}


1. Clone Project
git clone https://github.com/dineshkumararumugam-dev/banking-system.git

2. Configure Database
spring.datasource.url=jdbc:mysql://localhost:3306/banking_system
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

3. Run Application
mvn spring-boot:run

Server runs on:
http://localhost:8083


🧪 Testing
Use Postman for API testing
Send JSON body for POST/PUT requests
Verify responses for each endpoint


💡 What I Learned
REST API design with Spring Boot
Layered architecture (Controller-Service-Repository)
Exception handling in backend systems
MySQL integration with JPA/Hibernate
Real-world banking logic implementation


🚀 Future Enhancements
JWT Authentication & Authorization
Swagger API Documentation
Role-based access (Admin/User)
Transaction rollback using @Transactional
Deployment on cloud (AWS / Render)



👨‍💻 Author

Dineshkumar
Java Full Stack Developer
