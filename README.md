<h1 align="center">💸 ExpenseFlow</h1>

<p align="center">
  A secure personal finance backend where every user sees only their own money.<br/>
  Track expenses and income, organise them by category, and see weekly and monthly spending.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=for-the-badge" />
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" />
  <img src="https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge" />
</p>

<p align="center">
  <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/Akshita_Sharma_Portfolio_website/main/assets/portfolioimage/expense.PNG" alt="ExpenseFlow API tested in Postman" width="800" />
</p>

---

## ✨ Why this project

Finance data is the kind of data where a security bug is a serious bug. So I built this backend around one rule: **a logged-in user can only ever read or change their own records**, and that rule is checked in the service layer on every operation.

| 🔐 Secure by design | 🧱 Clean structure | 📖 Documented |
|---|---|---|
| JWT auth, BCrypt hashing, stateless sessions, ownership checks before every read, update and delete | Controller → Service → Repository, with DTOs and mappers so entities are never exposed | Interactive Swagger UI for every endpoint |

---

## 🚦 Project status

| Module | Status |
|---|---|
| Users: register, login, email and password updates | ✅ Done |
| Security: Spring Security, JWT, BCrypt | ✅ Done |
| Categories (with 10 default categories per user) | ✅ Done |
| Income: CRUD and total income | ✅ Done |
| Expenses: CRUD, weekly and monthly totals | ✅ Done |
| Validation, global exception handling, Swagger | ✅ Done |
| Unit tests (JUnit 5, Mockito) | ⏳ Next |
| Dashboard and reports, frontend, deployment | ⏳ Planned |

---

## 🚀 Features

| Area | What it does |
|---|---|
| **Users** | Register, login with a JWT, change email, change password (the current password is verified with BCrypt first) |
| **Categories** | 10 default categories created for every new user, custom categories, no duplicate names per user (case-insensitive), default ones can't be deleted |
| **Income** | Create, list, update and delete, with source and date, plus a total-income query |
| **Expenses** | Create, list, update and delete, with category, payment method and description, plus weekly and monthly totals |
| **Validation** | Bean Validation on every request: required fields, positive amounts, length limits |
| **Errors** | One consistent error format from a global exception handler |

---

## 🧭 How a request flows

```mermaid
sequenceDiagram
    participant C as Client
    participant F as JWT Filter
    participant S as Service
    participant D as PostgreSQL
    C->>F: Request + Authorization: Bearer token
    F->>F: Validate token, set authenticated user
    F->>S: Username from Authentication
    S->>S: Load user, check the resource belongs to them
    S->>D: Query
    D-->>C: Only that user's data
```

## 🗂️ Data model

```mermaid
erDiagram
    USER ||--o{ CATEGORY : owns
    USER ||--o{ EXPENSE : records
    USER ||--o{ INCOME : records
    CATEGORY ||--o{ EXPENSE : groups
```

---

## 🧠 Engineering decisions

**Ownership checked in the service layer.** Controllers read the username from Spring Security's `Authentication`; the service loads that user and compares it with the owner of the resource before anything is changed or deleted. Creating an expense also checks that the chosen category belongs to the same user.

**DTOs and mappers.** Request and response objects are separate from entities, so clients only send and receive the fields I choose.

**Safe password changes.** Changing a password requires the current password, entered twice, and checks it against the stored BCrypt hash before saving the new one.

**Defaults and uniqueness.** Every new user gets 10 default categories, and a user can't create two categories with the same name, ignoring case.

---

## 🐛 Problems I ran into

| Problem | How I solved it |
|---|---|
| Protected endpoints returned authorization errors after adding JWT | Wrote a custom JWT filter that fills Spring Security's `SecurityContextHolder` once the token is validated |
| Users must never see each other's data | Resolve the user from the authenticated username and check ownership before every business operation |
| Plain-text passwords are unsafe | Hash with BCrypt before saving, and verify with BCrypt at login and on password change |

---

## 🔌 API

Swagger UI is available at `http://localhost:8080/swagger-ui.html` once the app is running.

<details>
<summary><b>View all endpoints</b></summary>

| Method | Endpoint | Description |
|---|---|---|
| POST | `/user/register` | Create an account |
| POST | `/user/login` | Log in and receive a JWT |
| POST | `/categories` | Create a category |
| GET | `/categories` | List my categories |
| DELETE | `/categories/{categoryId}` | Delete a custom category |
| POST | `/income` | Create an income record |
| GET | `/income` | List my income records |
| PUT | `/income/{incomeId}` | Update an income record |
| DELETE | `/income/{incomeId}` | Delete an income record |
| POST | `/expenses` | Create an expense |
| GET | `/expenses` | List my expenses |
| PUT | `/expenses/{expenseId}` | Update an expense |
| DELETE | `/expenses/{expenseId}` | Delete an expense |
| GET | `/expenses/weekly` | Total of the last 7 days |
| GET | `/expenses/monthly` | Total of the last 30 days |

</details>

**Quick example**
```http
POST /user/login
{ "email": "user@example.com", "password": "••••••••" }
```
```json
{ "token": "eyJhbGciOi..." }
```
Send the token on later requests as `Authorization: Bearer <token>`.

---

## 🛠️ Tech stack

Java 21 · Spring Boot · Spring Security · JWT (JJWT) · Spring Data JPA · Hibernate · PostgreSQL · Maven · Springdoc OpenAPI (Swagger) · Lombok · BCrypt · Postman

---

## ▶️ Run it locally

```bash
git clone https://github.com/akshitasharma0683-dev/paisalekha.git
cd paisalekha
```
1. Create a database: `CREATE DATABASE expense_tracker;`
2. Set your connection details and a JWT secret as environment variables (never commit real credentials):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```
3. Start it:
```bash
mvn spring-boot:run
```

---

## 🗺️ Roadmap

- [ ] Unit tests with JUnit 5 and Mockito (services, then security)
- [ ] Move the weekly and monthly totals into database queries
- [ ] Dashboard APIs: balance and recent transactions
- [ ] Financial summaries and reports
- [ ] React frontend
- [ ] Docker deployment, CI/CD and a live demo

---

## 👩‍💻 Author

**Akshita Sharma** · Java / Full-Stack Developer
[LinkedIn](https://www.linkedin.com/in/akshita-sharma-188773219/) · akshitasharma0683@gmail.com
