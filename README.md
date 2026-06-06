# DemoBank Microservices Application

A robust, scalable banking backend built with **Spring Boot**, **Spring Cloud**, **MySQL**, **JWT Security**, and a **React.js** frontend.

---

## 🚀 Getting Started (Step-by-Step)

Follow these steps exactly to get the entire system (Backend + Frontend) up and running on your local machine.

### 1. Prerequisites
- **Java 17 or 21** installed.
- **Node.js & npm** installed (for the frontend).
- **MySQL Server** running on `localhost:3306`.
- **Database Configuration**: Ensure your MySQL `root` password is set to `MySql@123` (or update `application.yml` in each service's `src/main/resources`).

### 2. Run the Backend Services
Open a separate Terminal tab for each command below, starting from the project root (`DemoBank` folder):

1. **Start Eureka Server**
   ```sh
   ./gradlew :eureka-server:bootRun
   ```
2. **Start Auth Service**
   ```sh
   ./gradlew :auth-service:bootRun
   ```
3. **Start Core Services**
   - Account: `./gradlew :account-service:bootRun`
   - Transaction: `./gradlew :transaction-service:bootRun`
   - Credit Card: `./gradlew :credit-card-service:bootRun`
   - Loan: `./gradlew :loan-service:bootRun`
4. **Start API Gateway**
   ```sh
   ./gradlew :api-gateway:bootRun
   ```

### 3. Run the React Frontend
Open one more Terminal tab and run:

1. **Navigate to frontend**
   ```sh
   cd frontend
   ```
2. **Install & Start**
   ```sh
   npm install
   npm start
   ```
   *The app will open automatically at [http://localhost:3000](http://localhost:3000)*

---

## ✅ Demo Logins and Seed Data

All customer accounts are pre-populated on startup. Customer usernames run from `a@demobank` through `z@demobank`; passwords follow the same letter, such as `a@123`, `b@123`, and `z@123`.

| Role | Username | Password |
| :--- | :--- | :--- |
| **Admin** | `admin@demobank` | `admin@123` |

| Customer | Username | Password | User ID | Debit Account | Debit Balance | Loan Amount | Credit Limit | Credit Used |
| :--- | :--- | :--- | ---: | :--- | ---: | ---: | ---: | ---: |
| Customer A | `a@demobank` | `a@123` | 2 | `ACC1002` | $3,500.00 | $12,000 | $5,000 | $300 |
| Customer B | `b@demobank` | `b@123` | 3 | `ACC1003` | $5,095.25 | $15,050 | $5,900 | $520 |
| Customer C | `c@demobank` | `c@123` | 4 | `ACC1004` | $6,690.50 | $18,100 | $6,800 | $740 |
| Customer D | `d@demobank` | `d@123` | 5 | `ACC1005` | $8,285.75 | $21,150 | $7,700 | $960 |
| Customer E | `e@demobank` | `e@123` | 6 | `ACC1006` | $9,880.00 | $24,200 | $7,600 | $1,180 |
| Customer F | `f@demobank` | `f@123` | 7 | `ACC1007` | $10,375.25 | $27,250 | $8,500 | $1,175 |
| Customer G | `g@demobank` | `g@123` | 8 | `ACC1008` | $11,970.50 | $25,800 | $9,400 | $1,395 |
| Customer H | `h@demobank` | `h@123` | 9 | `ACC1009` | $13,565.75 | $28,850 | $10,300 | $1,615 |
| Customer I | `i@demobank` | `i@123` | 10 | `ACC1010` | $15,160.00 | $31,900 | $10,200 | $1,835 |
| Customer J | `j@demobank` | `j@123` | 11 | `ACC1011` | $16,755.25 | $34,950 | $11,100 | $2,055 |
| Customer K | `k@demobank` | `k@123` | 12 | `ACC1012` | $17,250.50 | $38,000 | $12,000 | $2,050 |
| Customer L | `l@demobank` | `l@123` | 13 | `ACC1013` | $18,845.75 | $41,050 | $12,900 | $2,270 |
| Customer M | `m@demobank` | `m@123` | 14 | `ACC1014` | $20,440.00 | $39,600 | $12,800 | $2,490 |
| Customer N | `n@demobank` | `n@123` | 15 | `ACC1015` | $22,035.25 | $42,650 | $13,700 | $2,710 |
| Customer O | `o@demobank` | `o@123` | 16 | `ACC1016` | $23,630.50 | $45,700 | $14,600 | $2,930 |
| Customer P | `p@demobank` | `p@123` | 17 | `ACC1017` | $24,125.75 | $48,750 | $15,500 | $2,925 |
| Customer Q | `q@demobank` | `q@123` | 18 | `ACC1018` | $25,720.00 | $51,800 | $15,400 | $3,145 |
| Customer R | `r@demobank` | `r@123` | 19 | `ACC1019` | $27,315.25 | $54,850 | $16,300 | $3,365 |
| Customer S | `s@demobank` | `s@123` | 20 | `ACC1020` | $28,910.50 | $53,400 | $17,200 | $3,585 |
| Customer T | `t@demobank` | `t@123` | 21 | `ACC1021` | $30,505.75 | $56,450 | $18,100 | $3,805 |
| Customer U | `u@demobank` | `u@123` | 22 | `ACC1022` | $31,000.00 | $59,500 | $18,000 | $3,800 |
| Customer V | `v@demobank` | `v@123` | 23 | `ACC1023` | $32,595.25 | $62,550 | $18,900 | $4,020 |
| Customer W | `w@demobank` | `w@123` | 24 | `ACC1024` | $34,190.50 | $65,600 | $19,800 | $4,240 |
| Customer X | `x@demobank` | `x@123` | 25 | `ACC1025` | $35,785.75 | $68,650 | $20,700 | $4,460 |
| Customer Y | `y@demobank` | `y@123` | 26 | `ACC1026` | $37,380.00 | $67,200 | $20,600 | $4,680 |
| Customer Z | `z@demobank` | `z@123` | 27 | `ACC1027` | $37,875.25 | $70,250 | $21,500 | $4,675 |

---

## 🛠️ System Features

### 👤 Admin Section
- **Security**: Access restricted to users with `ADMIN` role.
- **User Management**: List all registered users and delete accounts.
- **Bank Operations**: View customers, add balances, process refunds, and inspect immutable transaction logs.

### 💳 Customer Section
- **Self-Registration**: Users can create their own `username/password` via API.
- **Account View**: Real-time balance checking for accounts (e.g., `ACC1002` through `ACC1027`).
- **Money Transfers**: Send funds between accounts via the Transaction service.
- **Card & Loans**: Apply for new financial products and track status.

---

## 📬 Postman Quick-Start Guide
*All requests go to Port 8080 (Gateway)*

| Action | Method | URL | Body (JSON) |
| :--- | :--- | :--- | :--- |
| **Login** | `POST` | `/auth/login` | `{"username": "a@demobank", "password": "a@123"}` |
| **Register** | `POST` | `/auth/register` | `{"username": "me@bank", "password": "123", "email": "me@x.com"}` |
| **View Users** | `GET` | `/auth/users` | (Requires Admin Token) |
| **View Balance**| `GET` | `/accounts/ACC1002` | (Requires User Token) |

> **Note**: For all requests after login, add the token in Postman under **Authorization -> Bearer Token**.
