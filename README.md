# PayTabs Banking Transaction Processing POC

A Java-based two-system banking transaction processing proof of concept (POC), built using Spring Boot. The project demonstrates payment gateway validation, banking transaction processing, balance management, and transaction monitoring through separate services.

## 1. Architecture

The application consists of two independent Spring Boot services:

| Service | Port | Responsibility |
|---|---:|---|
| Payment Gateway | 8081 | Validates incoming transaction requests and routes supported card transactions |
| Banking Processor | 8082 | Validates cards and PINs, processes transactions, updates balances, and records transaction history |

**Transaction flow:**

Customer Dashboard → Payment Gateway → Banking Processor → Transaction Result

## 2. Technologies Used

- Java 25
- Spring Boot
- Maven
- REST APIs
- HTML, CSS and JavaScript
- JSON
- SHA-256 PIN hashing
- In-memory data storage

## 3. Project Structure

```text
java-paytabs-banking-poc/
├── banking-service/
│   └── src/main/java/com/paytabs/banking/
│       ├── controller/
│       ├── model/
│       └── service/
├── gateway-service/
│   └── src/main/java/com/paytabs/gateway/
│       ├── controller/
│       └── ProcessorClient.java
├── README.md
└── ...
```

## 4. Prerequisites

- Java 25 or compatible configured JDK
- Maven (or the included Maven Wrapper)
- Git

## 5. Running the Application

Start both services in separate terminals.

### Terminal 1: Banking Processor

```bash
cd banking-service
./mvnw spring-boot:run
```

The Banking Processor runs on:

`http://localhost:8082`

### Terminal 2: Payment Gateway

```bash
cd gateway-service
./mvnw spring-boot:run
```

The Payment Gateway runs on:

`http://localhost:8081`

### Dashboard

Open:

`http://localhost:8081`

In GitHub Codespaces, open the forwarded port 8081 using the Ports tab.

## 6. Demo Card

Use fictional demo credentials for testing:

| Field | Value |
|---|---|
| Card Number | 4111111111111111 |
| PIN | 1234 |
| Initial Balance | 10000 |

## 7. API Endpoints

### Payment Gateway — Port 8081

| Method | Endpoint | Description |
|---|---|---|
| POST | `/transaction` | Validate and process a transaction |
| GET | `/api/balance/{cardNumber}` | Retrieve card balance |
| GET | `/api/transactions` | Retrieve all transactions |
| GET | `/api/transactions/{cardNumber}` | Retrieve customer transaction history |

### Banking Processor — Port 8082

| Method | Endpoint | Description |
|---|---|---|
| POST | `/process` | Process a validated transaction |
| GET | `/api/balance/{cardNumber}` | Retrieve card balance |
| GET | `/api/transactions` | Retrieve all transactions |
| GET | `/api/transactions/{cardNumber}` | Retrieve customer transaction history |

## 8. Transaction Request Example

```bash
curl -X POST http://localhost:8081/transaction \
-H "Content-Type: application/json" \
-d '{"card_number":"4111111111111111","pin":"1234","amount":200,"type":"withdraw"}'
```

Supported transaction types:

- `withdraw`
- `topup`

The transaction amount must be greater than zero. Only supported card ranges are accepted by the Gateway.

## 9. Testing

Run the Banking Processor tests:

```bash
cd banking-service
./mvnw clean test
```

Run the Gateway tests:

```bash
cd gateway-service
./mvnw clean test
```

## 10. Dashboard Features

### Admin Dashboard

- View all recorded transactions.
- Refresh transaction records.
- Monitor transaction count.
- View transaction IDs, card numbers, types, amounts, statuses and timestamps.

### Customer Dashboard

- View customer transaction history.
- Check account balance.
- Initiate top-up transactions.
- Refresh transaction history.

## 11. Security and Limitations

- PINs are stored as SHA-256 hashes rather than plaintext.
- The Gateway validates card range, transaction type and amount.
- Transaction data is maintained in memory for demonstration purposes.
- This POC does not implement production authentication or actual role-based authorization.
- Card encryption at rest is not yet implemented.
- SHA-256 is used to meet the assessment's PIN-hashing requirement; production systems should use a salted, deliberately slow password-hashing algorithm.
- This application is an educational proof of concept and is not intended for real banking transactions.

## 12. Verified Functional Scenarios

- Successful card and PIN validation.
- Rejection of unsupported card ranges.
- Successful withdrawal.
- Successful top-up.
- Balance deduction and credit.
- Transaction recording and history retrieval.
- Gateway-to-Processor communication.
- Admin transaction monitoring.
- Customer transaction history.

