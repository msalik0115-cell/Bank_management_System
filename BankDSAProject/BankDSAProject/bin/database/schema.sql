-- Example schema for a future JDBC implementation (MySQL syntax)
CREATE DATABASE bank_dsa;
USE bank_dsa;

CREATE TABLE accounts (
    account_number INT PRIMARY KEY,
    holder_name VARCHAR(100) NOT NULL,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    CHECK (balance >= 0)
);

CREATE TABLE transactions (
    transaction_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    transaction_type VARCHAR(20) NOT NULL,
    account_number INT NOT NULL,
    receiver_account INT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number),
    FOREIGN KEY (receiver_account) REFERENCES accounts(account_number),
    CHECK (amount > 0)
);
