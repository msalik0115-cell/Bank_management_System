package bankdsa;

// DSA 4: Binary Search Tree. Searches accounts using account number as the key.
public class AccountBST {
    private static class Node {
        Account account;
        Node left, right;
        Node(Account account) { this.account = account; }
    }

    private Node root;

    public void insert(Account account) {
        root = insert(root, account);
    }

    private Node insert(Node node, Account account) {
        if (node == null) return new Node(account);
        if (account.getAccountNumber() < node.account.getAccountNumber())
            node.left = insert(node.left, account);
        else if (account.getAccountNumber() > node.account.getAccountNumber())
            node.right = insert(node.right, account);
        else node.account = account;
        return node;
    }

    public Account search(int accountNumber) {
        Node current = root;
        while (current != null) {
            if (accountNumber == current.account.getAccountNumber()) return current.account;
            current = accountNumber < current.account.getAccountNumber()
                    ? current.left : current.right;
        }
        return null;
    }
}
