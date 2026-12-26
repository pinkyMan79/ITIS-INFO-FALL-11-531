package one.terenin.fences;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.concurrent.locks.LockSupport;

public final class SpscQueue<E> {
    private final Object[] buffer;
    private final int mask;

    private long head;
    private long tail;

    private static final VarHandle HEAD, TAIL, ARRAY;
    static {
        try {
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            HEAD = lookup.findVarHandle(SpscQueue.class, "head", long.class);
            TAIL = lookup.findVarHandle(SpscQueue.class, "tail", long.class);
            ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Thread consumerThread; // PollThread
    private boolean waiting;

    private final static Object monitor = new Object();

    public SpscQueue(int capacity) {
        if (capacity <= 0 || (capacity & (capacity - 1)) != 0) {
            throw new IllegalArgumentException("Capacity must be a power of 2");
        }

        mask = capacity - 1;
        buffer = new Object[capacity];
    }

    public boolean offer(E e) {
        if (e == null) throw new NullPointerException("Null elements are not allowed");

        long tail = (long) TAIL.get(this);

        long head = (long) HEAD.getAcquire(this); // LoadLoad + StoreLoad mem fence

        if (tail - head > mask) {
            return false;
        }

        int index = (int) (tail & mask);

        ARRAY.set(buffer, index, e);

        TAIL.setRelease(this, tail + 1); // StoreStore + StoreLoad

        synchronized (monitor) {
            if (this.waiting) {
                monitor.notify(); // is there any thread in state WAITING or TIMED_WAITING, if yes flush
            }
        }

        return true;
    }

    // synchronized (monitor) {}
    //     ^
    // monitor enter -> lock (pointer) | adlock
    // critical section execution
    // monitor exit

    public E poll() {

        long head = (long) HEAD.get(this);

        long tail = (long) TAIL.getAcquire(this);

        if (head == tail) {
            return null;
        }

        int index = (int) (head & mask);

        E e = (E) ARRAY.get(buffer, index);
        ARRAY.set(buffer, index, null);

        HEAD.setRelease(this, head + 1);

        return e;
    }

    public E take() throws InterruptedException {
        consumerThread = Thread.currentThread();

        synchronized (monitor) {
            while (true) {
                E poll = poll();
                if (poll != null) {
                    return poll;
                }

                this.waiting = true;
                E poll1 = poll();
                if (poll1 != null) {
                    this.waiting = false;
                    return poll1;
                }

                monitor.wait(); // LockSupport.park(consumerThread); // RUNNING -> BLOCKED -> flush information about thread
                this.waiting = false;
            }
        }

    }
}

// Write multithreaded tests on SPSC Queue
// read article https://openjdk.org/jeps/193



// implement simple not thread safety SpscQueue
// try to add VarHandle through MethodHandles class
// Try to make data publication and visibility correct for m-env
// Try to optimize with notification and waiting system (poll thread)
