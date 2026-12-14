# Java DSA Bank Management System

A console-based Java project that demonstrates all seven DSA requirements from the supplied project-functionality list.

## Requirements
- JDK 17 or newer
- IntelliJ IDEA, Eclipse, or VS Code
- Maven (optional, for building with `mvn package`)

## Run in an IDE
1. Extract the ZIP file.
2. Open the `BankDSAProject` folder as a Maven project (or create a Java project and add `src/main/java`).
3. Run `bankdsa.Main`.

## Run from terminal
From the project folder:

```bash
javac -d out src/main/java/bankdsa/*.java
java -cp out bankdsa.Main
```

## Where each DSA is used
1. **Round Robin:** option 7 processes one pending transaction each time. Repeated processing gives each queued transaction its turn.
2. **Singly Linked List:** option 9 builds and displays an account list.
3. **Array:** option 10 converts the linked-list snapshot to an array and displays indexed records.
4. **BST:** options 3 and 11 search accounts by account number using a Binary Search Tree.
5. **Circular Queue:** deposit, withdrawal, and transfer requests wait in a fixed-size circular queue until processed.
6. **Doubly Linked List:** completed/failed transaction history can be displayed forward or backward.
7. **Linked List to Array:** option 10 explicitly demonstrates this transfer.

## Important behaviour
- Deposits, withdrawals, and transfers are queued first. Select option 7 to process the next queued transaction.
- A withdrawal/transfer fails if the sender has insufficient balance.
- This educational version stores data in memory. Data is lost when the program closes.
- The code is a learning project, not production banking software. It does not implement authentication, encryption, audit controls, concurrency protection, or real financial transaction guarantees.

## Database connection plan (MySQL or SQL Server)
The project uses a repository interface:
- `AccountRepository` defines the operations the service needs.
- `InMemoryAccountRepository` is the temporary implementation.
- Later, create `JdbcAccountRepository implements AccountRepository`, use JDBC `Connection`/`PreparedStatement`, and pass it to `BankService` in `Main`.

For transfers in a real database implementation, use a single SQL database transaction:
1. Start transaction (`setAutoCommit(false)`).
2. Read/check sender balance safely.
3. Debit sender and credit receiver.
4. Commit if both updates succeed; otherwise rollback.

Do not store passwords or PINs as plain text. Add proper authentication and validation before treating this as anything beyond a classroom demo.

## Suggested SQL schema
See `database/schema.sql`.
