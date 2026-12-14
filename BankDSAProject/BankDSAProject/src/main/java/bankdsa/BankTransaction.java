package bankdsa;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankTransaction {
    private final String type;
    private final int accountNumber;
    private final int receiverAccount;
    private final double amount;
    private final LocalDateTime dateTime;
    private String status;

    public BankTransaction(String type, int accountNumber, int receiverAccount,
                           double amount, String status) {
        this.type = type;
        this.accountNumber = accountNumber;
        this.receiverAccount = receiverAccount;
        this.amount = amount;
        this.status = status;
        this.dateTime = LocalDateTime.now();
    }

    public String getType() { return type; }
    public int getAccountNumber() { return accountNumber; }
    public int getReceiverAccount() { return receiverAccount; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        String receiver = receiverAccount == 0 ? "" : " | To: " + receiverAccount;
        return dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) +
                " | " + type + " | Account: " + accountNumber + receiver +
                " | Amount: Rs. " + String.format("%.2f", amount) +
                " | " + status;
    }
}
