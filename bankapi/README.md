# Bank REST API

A simple banking REST API built with Java, Spring Boot, JdbcTemplate, MySQL and Maven.

## Features

- View all accounts or one account
- Deposit, withdraw and transfer money
- View the transaction history of an account
- Rejects zero or negative amounts and insufficient balance
- Uses `@Transactional`, so a failed transfer is rolled back

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/accounts` | All accounts |
| GET | `/accounts/{accNo}` | One account |
| POST | `/accounts/{accNo}/deposit?amount=500` | Deposit |
| POST | `/accounts/{accNo}/withdraw?amount=100` | Withdraw |
| POST | `/accounts/{accNo}/transfer?to=102&amount=100` | Transfer |
| GET | `/accounts/{accNo}/history` | Transaction history |

## Database setup

```sql
CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE account (
    acc_no INT PRIMARY KEY,
    owner VARCHAR(50),
    balance DECIMAL(10,2)
);

CREATE TABLE history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    acc_no INT,
    type VARCHAR(20),
    amount DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO account VALUES (101, 'Sia', 2000), (102, 'Vamsi', 3000);
```

## How to run

Requires Java 21 and MySQL. In PowerShell, from the project folder:

```powershell
$env:DB_PASSWORD="your_password"
.\mvnw spring-boot:run
```

The app starts at `http://localhost:8080`.

The default MySQL user is `root`. You can change it in `src/main/resources/application.properties`.

## Example

```powershell
curl.exe -i -X POST "http://localhost:8080/accounts/101/transfer?to=102&amount=100"
```

## Planned

- Create and delete accounts
- Controller, Service and Repository layers