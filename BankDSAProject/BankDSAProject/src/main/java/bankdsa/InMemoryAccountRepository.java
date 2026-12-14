package bankdsa;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Temporary storage for this version. Data resets when the program closes.
public class InMemoryAccountRepository implements AccountRepository {
    private final Map<Integer, Account> accounts = new LinkedHashMap<>();

    public boolean add(Account account) {
        if (accounts.containsKey(account.getAccountNumber())) return false;
        accounts.put(account.getAccountNumber(), account);
        return true;
    }

    public Account findByAccountNumber(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }

    public boolean update(Account account) {
        if (!accounts.containsKey(account.getAccountNumber())) return false;
        accounts.put(account.getAccountNumber(), account);
        return true;
    }
}
