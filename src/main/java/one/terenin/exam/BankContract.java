package one.terenin.exam;

public interface BankContract {
    void withdraw(String accountId, long amount);
    void deposit(String accountId, long amount);
    void transfer(String accountIdFrom, String accountIdTo, long amount);
}
