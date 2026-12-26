package one.terenin.exam.exception.codes;

public enum Cases {
    INIT_EXCEPTION(1, "The account map can not be null."),
    ACCOUNT_IS_NOT_EXISTS(2, "The operation can not be performed because of account is not exists"),
    NOT_ENOUGH_MONEY(3, "..."),
    ;

    public final int code;
    public final String descShort;

    Cases(int code, String descShort) {
        this.code = code;
        this.descShort = descShort;
    }
}
