package one.terenin.fences;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;


// cas (spin locks, non mutex)
// thread safety collections

// io - input and output (InputStream, OutputStream)
// see io interfaces
// char and byte streams
// ...

public class ABParallelPrinter {
    // change ab printer from synchronized to non locking CAS (Atomics)

    // ABABABABABABABAB

    private static int rounds = 101;
    private static final Object monitor = new Object();

    private static boolean isAPrinted = false;

    public static void main(String[] args) {

        // Thread pool is abstraction that provides some b est practices on thread creation
        // 1 - task-queue
        // 2 - limit of threads
        // 3 - correct behavior on situation when the tasks and threads is overloaded
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue<>(10);

        ThreadPoolExecutor tpe = new ThreadPoolExecutor(
                2,
                2,
                1000,
                TimeUnit.MILLISECONDS,
                arrayBlockingQueue,
                Thread::new,
                (runnable, threadPoolExecutor) -> {
                    System.out.println("Task %s is rejected".formatted(runnable));
                }
        );

        Future<?> submit = tpe.submit(() -> {
            synchronized (monitor) {
                while (true) {
                    if (isAPrinted && rounds > 0) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    if (rounds == 0) {
                        break;
                    }

                    System.out.print("A ");
                    rounds--;
                    isAPrinted = true;
                    monitor.notify();
                }
            }
        });

        Future<?> submit1 = tpe.submit(() -> {
            synchronized (monitor) {
                while (true) {
                    if (!isAPrinted && rounds > 0) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    if (rounds == 0) {
                        break;
                    }

                    System.out.print("B ");
                    rounds--;
                    isAPrinted = false;
                    monitor.notify();
                }
            }
        });

        tpe.shutdown();
    }
}
