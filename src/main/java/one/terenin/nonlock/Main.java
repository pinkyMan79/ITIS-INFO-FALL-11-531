package one.terenin.nonlock;


import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    // volatile

    // thread 1 -> commonCounter -> 10_000
    // thread 2 -> 10_000 (+1 -> 10_000 -> 10_000 +1  -> 10_001) -> 10_001
    // thread 3 -> 10_000 (+1 -> 10_000 -> 10_000 +1  -> 10_001) -> 10_001

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        ArrayList<Future<?>> tasks = new ArrayList<>();

        Counter counter = new Counter();

        for (int i = 0; i < 10; i++) {
            Future<?> submit = executorService.submit(() -> {
                for (int j = 0; j < 1_000; j++) { // 100_000_000
                    counter.addition(1);
                }
            });
            tasks.add(submit);
        }

        tasks.forEach(it -> {
            try {
                it.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        });


        System.out.println(counter.getState());

        executorService.shutdownNow();
    }

    public static <T> CompletableFuture<T> toCompletableFuture(Future<T> future, ExecutorService executor) {
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        executor.submit(() -> {
            try {
                completableFuture.complete(future.get());
            } catch (Exception e) {
                completableFuture.completeExceptionally(e);
            }
        });
        return completableFuture;
    }

}
