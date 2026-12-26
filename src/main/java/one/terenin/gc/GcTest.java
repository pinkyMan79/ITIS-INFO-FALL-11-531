package one.terenin.gc;

import java.util.ArrayList;
import java.util.List;
// write java code
// javac -> .java -> .class
// java -> bootstrap classloader (native) [java.base, Object.class....]
// bootstrap classloder -> loding classloders ->
// bytes of static data (class) -> metaspace (static data store, classes, constants...)



public class GcTest {
    public static void main(String[] args) throws InterruptedException {
        long iteration = 0;

        List<byte[]> bytes = new ArrayList<>();

        while (true) {
            byte[] garbage = null;
            try {
                garbage = new byte[1024 * 1024]; // 1 mb
                bytes.add(garbage);
                iteration++;

                if (iteration % 10 == 0) {
                    long start = System.currentTimeMillis();
                    System.gc(); // + stop the world
                    long duration = System.currentTimeMillis() - start;

                    long freeMemory = Runtime.getRuntime().freeMemory() / (1024 * 1024);
                    long totalMemory = Runtime.getRuntime().totalMemory() / (1024 * 1024);

                    System.out.println("iter: %s, free: %s, total: %s, gc spend: %s".formatted(iteration, freeMemory, totalMemory, duration));
                }
            } finally {
                bytes.remove(garbage);
                // person.setGarbage(null)
                //
            }

            Thread.sleep(50); // moving our curr thread to state timed_waiting
        }
    }
}
