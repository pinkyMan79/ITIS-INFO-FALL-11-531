package one.terenin.exam;

import one.terenin.exam.exception.RootCausedException;
import one.terenin.exam.exception.codes.Cases;

import java.util.Map;

public class BankCoreService implements BankContract {

    private final Map<String, Account> accountMap;

    public BankCoreService(Map<String, Account> accountMap) {
        if (accountMap == null) {
            throw new RootCausedException(Cases.INIT_EXCEPTION);
        }
        this.accountMap = accountMap;
    }

    @Override
    public void withdraw(String accountId, long amount) {
        Account account = accountMap.get(accountId);
        if (account == null) {
            throw new RootCausedException(Cases.ACCOUNT_IS_NOT_EXISTS);
        }

        long diff = account.getAmountCopeiks() - amount;
        if (diff < 0) {
            throw new RootCausedException(Cases.NOT_ENOUGH_MONEY);
        }

        account.setAmountCopeiks(diff);
    }

    @Override
    public void deposit(String accountId, long amount) {
        // implement deposit, add verifications and so on
    }

    @Override
    public void transfer(String accountIdFrom, String accountIdTo, long amount) {

    }
}
