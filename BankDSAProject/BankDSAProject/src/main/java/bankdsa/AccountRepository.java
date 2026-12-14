package bankdsa;

import java.util.List;

// Database-ready interface: later replace the in-memory class with a JDBC implementation.
public interface AccountRepository {
    boolean add(Account account);
    Account findByAccountNumber(int accountNumber);
    List<Account> findAll();
    boolean update(Account account);
}
