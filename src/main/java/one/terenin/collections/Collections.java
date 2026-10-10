package one.terenin.collections;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Collections {
    // <>

    public static void main(String[] args) {
        Object o = new Object();
        System.out.println(o.hashCode());

        Object o1 = new Object();
        System.out.println(o1.hashCode());
        System.out.println(o.equals(o1));

        Object o2 = new Object();
        System.out.println(o2.hashCode());

        Set set = new HashSet();
        set.add(o);
        set.add(o);

        // 1 (1); 1 << 4 (10000) -> 2^4 -> 16

        set.add(o1);
        set.add(o1);

        Map.Entry<String, Object> key = Map.entry("key", o);

        Map.Entry[] mapVector = new Map.Entry[16];
        Map.Entry entry = mapVector[key.hashCode() % 16];
        if (entry != null) {
            // iterator
            // entry.key != keyToPut.key;
            // move forward to end (null)
            // next (null) = entry
        } else {
            mapVector[key.hashCode() % 16] = key;
        }

        // 16 -> 17
        // hash() % 16 -> hash() % 17

        set.add(o2);
        set.add(o2);

        set.add("");
        set.add("");

        System.out.println(set);

        HashMap<String, String> recordMap = new HashMap<>(100, 0.75f);
        recordMap.put("rec1", "Thu 12:10");
        recordMap.put("rec2", "Thu 2:10");

        for (String s : recordMap.keySet()) {
            System.out.println(recordMap.get(s));
        }

        try {
            countValues(new HashMap<String, AbstractMap<?, ?>>());
        } catch (Exception e) {
            System.out.println("Catch exception");
        }

        example();
    }

    // provide exceptions to your own java collection
    // any behavior that you want

    public static int example() {
        try {
            return countValues(null);
        } catch (Exception e) {
            return -1;
        } finally {
            System.out.println("This will be executed always");
        }
    }

    class ChildMap<K, V> extends HashMap<K, V> {

    }

    // interface (saving elements + getting elements)
    // 1 write your own collection (any, node -> hash-set)
    // 2 <K, V>

    // V put(K key, V value)

    public static int countValues(Map<? extends CharSequence, ? super HashMap<?, ?>> map) throws Exception {
        if (map == null) { // pointer of exec
            throw new Exception("Null is appeared. Abort."); // interrupting exec
        }
        return map.values().size();
    }

    static class Record {
        private String name;

        public Record(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }
}
