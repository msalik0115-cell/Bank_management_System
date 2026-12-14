package bankdsa;

import java.util.List;

public class BankService {
    private final AccountRepository repository;
    private final CircularQueue<BankTransaction> pendingQueue = new CircularQueue<>(100);
    private final DoublyLinkedList<BankTransaction> history = new DoublyLinkedList<>();

    public BankService(AccountRepository repository) {
        this.repository = repository;
    }

    public boolean createAccount(int number, String name, double openingBalance) {
        if (number <= 0 || name == null || name.isBlank() || openingBalance < 0) return false;
        return repository.add(new Account(number, name.trim(), openingBalance));
    }

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    public Account findAccount(int number) {
        return repository.findByAccountNumber(number);
    }

    public boolean submitDeposit(int number, double amount) {
        return queueTransaction(new BankTransaction("DEPOSIT", number, 0, amount, "PENDING"));
    }

    public boolean submitWithdrawal(int number, double amount) {
        return queueTransaction(new BankTransaction("WITHDRAWAL", number, 0, amount, "PENDING"));
    }

    public boolean submitTransfer(int from, int to, double amount) {
        return queueTransaction(new BankTransaction("TRANSFER", from, to, amount, "PENDING"));
    }

    private boolean queueTransaction(BankTransaction transaction) {
        if (transaction.getAmount() <= 0) return false;
        if (repository.findByAccountNumber(transaction.getAccountNumber()) == null) return false;
        if (transaction.getType().equals("TRANSFER") &&
                repository.findByAccountNumber(transaction.getReceiverAccount()) == null) return false;
        return pendingQueue.enqueue(transaction);
    }

    // Round Robin: each call processes one item from the circular pending queue.
    public void processNextTransaction() {
        BankTransaction transaction = pendingQueue.dequeue();
        if (transaction == null) {
            System.out.println("No pending transactions.");
            return;
        }

        Account from = repository.findByAccountNumber(transaction.getAccountNumber());
        boolean success = false;

        if (from != null && transaction.getType().equals("DEPOSIT")) {
            from.setBalance(from.getBalance() + transaction.getAmount());
            success = repository.update(from);
        } else if (from != null && transaction.getType().equals("WITHDRAWAL")) {
            if (from.getBalance() >= transaction.getAmount()) {
                from.setBalance(from.getBalance() - transaction.getAmount());
                success = repository.update(from);
            }
        } else if (from != null && transaction.getType().equals("TRANSFER")) {
            Account to = repository.findByAccountNumber(transaction.getReceiverAccount());
            if (to != null && from.getBalance() >= transaction.getAmount()) {
                from.setBalance(from.getBalance() - transaction.getAmount());
                to.setBalance(to.getBalance() + transaction.getAmount());
                repository.update(from);
                repository.update(to);
                success = true;
            }
        }

        transaction.setStatus(success ? "COMPLETED" : "FAILED");
        history.add(transaction);
        System.out.println(transaction.getStatus() + ": " + transaction);
    }

    public int pendingCount() { return pendingQueue.size(); }
    public void showHistoryForward() { history.displayForward(); }
    public void showHistoryBackward() { history.displayBackward(); }
}
