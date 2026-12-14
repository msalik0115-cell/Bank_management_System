package bankdsa;

public class Account {
    private final int accountNumber;
    private String holderName;
    private double balance;

    public Account(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public void setHolderName(String holderName) { this.holderName = holderName; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "Account No: " + accountNumber +
                " | Name: " + holderName +
                " | Balance: Rs. " + String.format("%.2f", balance);
    }
}
