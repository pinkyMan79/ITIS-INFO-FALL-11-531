package one.terenin.exam;

public class Account {
    private final String accountId;
    private final String userId;

    private long amountCopeiks = 0;

    public Account(String accountId, String userId) {
        this.accountId = accountId;
        this.userId = userId;
    }

    public String getAccountId() {
        return accountId;
    }

    public long getAmountCopeiks() {
        return amountCopeiks;
    }

    public void setAmountCopeiks(long amountCopeiks) {
        this.amountCopeiks = amountCopeiks;
    }

    public String getUserId() {
        return userId;
    }
}
