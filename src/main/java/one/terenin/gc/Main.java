package one.terenin.gc;

import java.util.ArrayList;

public class Main { // service

   static ArrayList<String> strings = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ArrayList<Integer> integers = new ArrayList<>();
            ArrayList<Double> doubles = new ArrayList<>();


            String s = "a".intern(); // "a" not exist -> ref (link) on "a"
            String s2 = "a"; // "a" exist -> returning already existing link

            System.out.println(s == s2);
            String s1 = new String();

            // Create loop
            // in loop create objects
            // every 10 executiion of loop
            // System.gc()
            // + logs
            // while (true)
            //

            strings.add(s); // -> reference a[lastidx] = s
        } finally {
            strings.clear();
            System.gc(); // manually
            // system timer (scheduled periodic job) -> System.gc();
            // clean jvm
            // stop the world --
        }
    }
}
