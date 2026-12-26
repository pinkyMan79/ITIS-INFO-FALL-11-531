package one.terenin.fences;

import java.util.concurrent.atomic.AtomicInteger;
public class StoreBufferDemo {

    static int x, y, r1, r2;
    static volatile int round = 0;
    static final AtomicInteger finished = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        final int rounds = 1_000_000;
        Thread a = worker(rounds, () -> {
            x = 1;
            r1 = y;
        });

        Thread b = worker(rounds, () -> {
            y = 1;
            r2 = x;
        });

        a.start();
        b.start();

        int bothZero = 0;

        for (int i = 1; i <= rounds; i++) {
            x = 0; y = 0;
            finished.set(0);
            round = i;
            while (finished.get() < 2) Thread.onSpinWait();
            if (r1 == 0 && r2 == 0) bothZero++;
        }

        a.join();
        b.join();
        System.out.printf("Diff on 0: %d times on %d%n", bothZero, rounds);
    }

    static Thread worker(int rounds, Runnable body) {
        return new Thread(() -> {
            for (int i = 1; i <= rounds; i++) {
                while (round != i) Thread.onSpinWait();
                body.run();
                finished.incrementAndGet();
            }
        });
    }
}