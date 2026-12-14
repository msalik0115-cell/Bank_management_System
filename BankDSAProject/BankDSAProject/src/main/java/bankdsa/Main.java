package bankdsa;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final BankService bank =
            new BankService(new InMemoryAccountRepository());

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> showAccounts();
                case 3 -> searchAccount();
                case 4 -> submitDeposit();
                case 5 -> submitWithdrawal();
                case 6 -> submitTransfer();
                case 7 -> processPending();
                case 8 -> showHistory();
                case 9 -> linkedListDemo();
                case 10 -> arrayDemo();
                case 11 -> bstDemo();
                case 12 -> System.out.println("Pending transactions: " + bank.pendingCount());
                case 0 -> System.out.println("Thank you for using the Bank Management System.");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n========== BANK MANAGEMENT SYSTEM ==========");
        System.out.println("1. Create Account");
        System.out.println("2. Display All Accounts");
        System.out.println("3. Search Account (BST)");
        System.out.println("4. Deposit (add to pending queue)");
        System.out.println("5. Withdraw (add to pending queue)");
        System.out.println("6. Transfer (add to pending queue)");
        System.out.println("7. Process Next Transaction (Round Robin)");
        System.out.println("8. Transaction History (Doubly Linked List)");
        System.out.println("9. Display Accounts using Linked List");
        System.out.println("10. Transfer Linked List to Array");
        System.out.println("11. Build/Search BST");
        System.out.println("12. Show Pending Transaction Count");
        System.out.println("0. Exit");
        System.out.println("============================================");
    }

    private static void createAccount() {
        int number = readInt("Account number: ");
        System.out.print("Account holder name: ");
        String name = input.nextLine();
        double balance = readDouble("Opening balance: Rs. ");
        System.out.println(bank.createAccount(number, name, balance)
                ? "Account created successfully." : "Could not create account. Check details or duplicate number.");
    }

    private static void showAccounts() {
        List<Account> accounts = bank.getAllAccounts();
        if (accounts.isEmpty()) System.out.println("No accounts found.");
        else for (Account account : accounts) System.out.println(account);
    }

    private static void searchAccount() {
        int number = readInt("Enter account number: ");
        Account account = bank.findAccount(number);
        System.out.println(account == null ? "Account not found." : account);
    }

    private static void submitDeposit() {
        int number = readInt("Account number: ");
        double amount = readDouble("Deposit amount: Rs. ");
        System.out.println(bank.submitDeposit(number, amount)
                ? "Deposit added to pending queue. Process it from menu option 7."
                : "Could not add deposit. Check account and amount.");
    }

    private static void submitWithdrawal() {
        int number = readInt("Account number: ");
        double amount = readDouble("Withdrawal amount: Rs. ");
        System.out.println(bank.submitWithdrawal(number, amount)
                ? "Withdrawal added to pending queue. Process it from menu option 7."
                : "Could not add withdrawal. Check account and amount.");
    }

    private static void submitTransfer() {
        int from = readInt("Sender account number: ");
        int to = readInt("Receiver account number: ");
        double amount = readDouble("Transfer amount: Rs. ");
        System.out.println(bank.submitTransfer(from, to, amount)
                ? "Transfer added to pending queue. Process it from menu option 7."
                : "Could not add transfer. Check account numbers and amount.");
    }

    private static void processPending() {
        bank.processNextTransaction();
    }

    private static void showHistory() {
        System.out.println("\n1. Oldest to newest");
        System.out.println("2. Newest to oldest");
        int choice = readInt("Choice: ");
        if (choice == 1) bank.showHistoryForward();
        else if (choice == 2) bank.showHistoryBackward();
        else System.out.println("Invalid choice.");
    }

    private static void linkedListDemo() {
        SinglyLinkedList<Account> list = new SinglyLinkedList<>();
        for (Account account : bank.getAllAccounts()) list.add(account);
        System.out.println("Accounts stored in Singly Linked List:");
        list.display();
    }

    private static void arrayDemo() {
        SinglyLinkedList<Account> list = new SinglyLinkedList<>();
        for (Account account : bank.getAllAccounts()) list.add(account);
        Object[] array = list.toArray();
        System.out.println("Linked List transferred to Array. Array size: " + array.length);
        for (int i = 0; i < array.length; i++)
            System.out.println("Index " + i + ": " + array[i]);
    }

    private static void bstDemo() {
        AccountBST tree = new AccountBST();
        for (Account account : bank.getAllAccounts()) tree.insert(account);
        int number = readInt("Enter account number to search in BST: ");
        Account result = tree.search(number);
        System.out.println(result == null ? "Account not found in BST." : result);
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try { return Double.parseDouble(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid amount."); }
        }
    }
}
