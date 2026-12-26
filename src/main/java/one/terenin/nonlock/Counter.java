package one.terenin.nonlock;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {

    private AtomicInteger counter = new AtomicInteger(0);

    // spin (while true)
    // int curr = counter.get()
    // int tryToPut = curr + 1;
    // if ([counter.get == curr -> counter.set(tryToPut)]) {
    //      skip;
    //      // CMPXCHNG curr, wantTo -> atomic registers [default -> safe -> atomic]
    // }

    public void addition(int inc) {
        counter.addAndGet(inc); // ++i
    }

    public int getState() {
        return counter.get();
    }
}
