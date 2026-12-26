package one.terenin.exam.exception;

import one.terenin.exam.exception.codes.Cases;

public class RootCausedException extends RuntimeException {
    public RootCausedException(Cases cases) {
        super(cases.descShort);
        System.out.printf("EXCEPTION CODE IS: %s%n", cases.code);
    }
}
