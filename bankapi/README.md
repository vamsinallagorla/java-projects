# Bank REST API

A simple banking REST API built with Java, Spring Boot, JdbcTemplate, MySQL and Maven.

## Features

- View all accounts or one account
- Deposit, withdraw and transfer money
- View the transaction history of an account
- Rejects zero or negative amounts and insufficient balance
- Uses `@Transactional`, so a failed transfer is rolled back
- Creation and Deletion of Account 
- Duplicate accounts not allowed and validate initial balance is not lessthan zero
- Deleting missing Account return "Account not found"
- Postman collection included for testing the APIs
- Web page built with HTML and Javascript(open/index.html)

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/accounts` | All accounts |
| GET | `/accounts/{accNo}` | One account |
| POST | `/accounts/{accNo}/deposit?amount=500` | Deposit |
| POST | `/accounts/{accNo}/withdraw?amount=100` | Withdraw |
| POST | `/accounts/{accNo}/transfer?to=102&amount=100` | Transfer |
| GET | `/accounts/{accNo}/history` | Transaction history |
| POST |`/accounts?accNo=103&owner=Ravi&balance=2000`| Create Account|
| PUT |`/accounts/{accNo}/?owner=priya`| Change owner Name |
| DELETE |`/accounts/{accNo}`| Delete Account |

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
    accNo INT,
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

