# TP 18: gRPC Service with Spring Boot

This project implements a bank account management service using **gRPC** and **Spring Boot**.

## Features

- **Protocol Buffers**: Schema-first design using `account.proto`.
- **Services**:
    - `CreateAccount`: Create a new bank account.
    - `GetAccount`: Retrieve account details by ID.
    - `GetAccounts`: List all accounts.
    - `DeleteAccount`: Remove an account.
- **Persistence**: Uses Spring Data JPA with H2 Database.

## Prerequisites

- Java 17
- Maven

## Running the Application

1.  **Start the Server**:
    ```bash
    mvn spring-boot:run
    ```
    The gRPC server will start on port `9090`.

2.  **Testing with BloomRPC**:
    - Import `src/main/proto/account.proto`.
    - Connect to `localhost:9090`.

## Verification Screenshots

### 1. Creating an Account
Sending a `CreateAccountRequest` via BloomRPC.

![Create Account](bloomrpc_create.png)

### 2. Listing Accounts
Retrieving the list of accounts using `GetAccountsRequest`.

![Get Accounts](bloomrpc_list.png)
