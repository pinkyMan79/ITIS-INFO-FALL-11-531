package one.terenin.multithreading;

public class Main {
    public static void main(String[] args) {
        // S(N) = 1 / (s + ((1 - s) / N))
        // Amdal's law -> acceleration of your application using N cores
        // s -> code that is not able to split in multithreaded env.
        // N -> count of cores (count of physical threads)
        // (10 %  -> !m-env) N -> inf (lim) -> x10 ( < 1%)
        // (90 % -> !m-env) N -> inf (lim) -> x1.1

        // concurrency -> same time -> works on single thread -> 2 task (green threads)
        // parallelism -> same -> tasks physically works on different threads

        System.out.println(Thread.currentThread().getName());

        Thread thread = new Thread(() -> System.out.println("new notation"));
        thread.start();

        // platform -> since java 1
        // virtual -> appeared in java 21
    }
}
