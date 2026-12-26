package one.terenin.jit;

import java.util.Arrays;

public class Calculator {
    // 1,2,3 -> 6 -> 1*2*3
    public static int calculate(int[] input) {
        return Arrays.stream(input).reduce((acc, x) -> acc * x).getAsInt();
    }
}
