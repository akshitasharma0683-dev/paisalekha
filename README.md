<p align="center">
  <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/paisalekha-frontend/main/docs/screenshots/banner.svg" alt="PaisaLekha Backend" width="100%" />
</p>

<p align="center">
  <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/paisalekha-frontend/main/src/assets/paisalekha-logo.svg" alt="PaisaLekha logo" width="90" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=for-the-badge" />
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" />
  <img src="https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" />
  <img src="https://img.shields.io/badge/JUnit_5-25A162?style=for-the-badge&logo=junit5&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge" />
</p>

<p align="center">
  <a href="https://github.com/akshitasharma0683-dev/paisalekha-frontend"><b>Frontend repo (React)</b></a> ·
  <a href="LIVE_DEMO_LINK">Live demo</a> ·
  <a href="#-api">API</a> ·
  <a href="#-run-it-locally">Run locally</a>
</p>

<p align="center">
  <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/paisalekha-frontend/main/docs/screenshots/dashboard.PNG" alt="PaisaLekha dashboard" width="900" />
</p>

---

## ✨ Why this project

Finance data is the kind of data where a security bug is a serious bug. So I built this backend around one rule: **a logged-in user can only ever read or change their own records**, and that rule is checked in the service layer on every operation.

| 🔐 Secure by design | 🧱 Clean structure | 📖 Documented |
|---|---|---|
| JWT auth, BCrypt hashing, stateless sessions, ownership checks before every update and delete | Controller → Service → Repository, with DTOs and mappers so entities are never exposed | Interactive Swagger UI for every endpoint |

---

## 🖥️ How it fits together

<p align="center">
  <img src="https://github.com/akshitasharma0683-dev/paisalekha-frontend/blob/main/docs/screenshots/architecture.svg" alt="PaisaLekha architecture" width="100%" />
</p>

The React frontend lives in its own repo: [paisalekha-frontend](https://github.com/akshitasharma0683-dev/paisalekha-frontend).

---

## 🖼️ What it powers

The React frontend consumes this API. Every number below comes from the endpoints in this repo.

| Income | Expenses |
|---|---|
| <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/paisalekha-frontend/main/docs/screenshots/income.PNG" alt="Income page" /> | <img src="https://raw.githubusercontent.com/akshitasharma0683-dev/paisalekha-frontend/main/docs/screenshots/expense.PNG" alt="Expenses page" /> |

---

## 🚦 Project status

| Module | Status |
|---|---|
| Users: register, login, email and password updates | ✅ Done |
| Security: Spring Security, JWT, BCrypt | ✅ Done |
| Categories (with default categories for every user) | ✅ Done |
| Income: CRUD and total income | ✅ Done |
| Expenses: CRUD, weekly and monthly totals | ✅ Done |
| Dashboard: totals, balance, counts, recent expenses | ✅ Done, tested with Postman and the UI |
| Validation, global exception handling, Swagger | ✅ Done |
| React frontend | ✅ Built (separate repo) |
| Unit tests (JUnit 5) | 🟡 Started: calculation logic and validation errors |
| Deployment | ⏳ Planned |

---

## 🚀 Features

| Area | What it does |
|---|---|
| **Users** | Register, login with a JWT, change email, change password (the current password is verified with BCrypt first) |
| **Categories** | Default categories created for every new user, custom categories, no duplicate names per user (case-insensitive), default ones can't be deleted |
| **Income** | Create, list, update and delete, with source and date, plus a total-income query |
| **Expenses** | Create, list, update and delete, with category, payment method and description, plus weekly and monthly totals |
| **Dashboard** | One call returns total income, total expenses, balance, category count, expense count and the five most recent expenses |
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

**Dashboard built from existing pieces.** Total income and total expenses come from repository aggregation queries, the counts from `countByUser`, and the latest expenses from `findTop5ByUserOrderByExpenseDateDesc`. Recent expenses are returned as DTOs, never as JPA entities.

**DTOs and mappers.** Request and response objects are separate from entities, so clients only send and receive the fields I choose.

**Safe password changes.** Changing a password requires the current password, entered twice, and checks it against the stored BCrypt hash before saving the new one.

**Defaults and uniqueness.** Every new user gets a set of default categories, and a user can't create two categories with the same name, ignoring case.

---

## 🐛 Problems I ran into

| Problem | How I solved it |
|---|---|
| Protected endpoints returned authorization errors after adding JWT | Wrote a custom JWT filter that fills Spring Security's `SecurityContextHolder` once the token is validated |
| Users must never see each other's data | Resolve the user from the authenticated username and check ownership before every business operation |
| Plain-text passwords are unsafe | Hash with BCrypt before saving, and verify with BCrypt at login and on password change |
| The browser blocked the React app from calling the API | Added a CORS configuration that allows the frontend's origin and the `Authorization` header |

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
| GET | `/dashboard` | Totals, balance, counts and the 5 latest expenses |

**Dashboard response**

| Field | Meaning |
|---|---|
| `totalIncome` | Sum of all income records |
| `totalExpense` | Sum of all expense records |
| `balance` | Total income minus total expenses |
| `totalCategories` | Number of the user's categories |
| `expenseCount` | Number of the user's expenses |
| `recentExpenses` | The five latest expenses |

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

Java 21 · Spring Boot · Spring Security · JWT (JJWT) · Spring Data JPA · Hibernate · PostgreSQL · Maven · Springdoc OpenAPI (Swagger) · JUnit 5 · Lombok · BCrypt · Postman

---

## ▶️ Run it locally

```bash
git clone https://github.com/akshitasharma0683-dev/paisalekha.git
cd paisalekha
```
1. Create a database: `CREATE DATABASE expense_tracker;`
2. Set your connection details, a JWT secret and the frontend URL as environment variables (never commit real credentials):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```
3. Start it:
```bash
mvn spring-boot:run
```
The API runs at `http://localhost:8080`. To use it with the React app, start the [frontend](https://github.com/akshitasharma0683-dev/paisalekha-frontend) as well.

## 🧪 Tests

```bash
mvn test
```
The current tests cover the calculation methods (totals and balance) and the validation exceptions. Tests for the ownership rules and the category rules are next.

---

## ⚠️ Known limitations

- The weekly and monthly totals still load the user's expenses and filter them in Java. The income and expense totals use database aggregation queries.
- Test coverage is still basic, and there are no security or repository tests yet.
- The frontend keeps the JWT in the browser's `localStorage`, which is fine for a portfolio project but not ideal for production.

---

## 🗺️ Roadmap

- [ ] Tests for ownership rules and category rules
- [ ] Move the weekly and monthly totals into database queries
- [ ] Financial reports and analytics
- [ ] Docker deployment, CI/CD and a live demo

---

## 👩‍💻 Author

**Akshita Sharma** · Java / Full-Stack Developer
[LinkedIn](https://www.linkedin.com/in/akshita-sharma-188773219/) · akshitasharma0683@gmail.com
