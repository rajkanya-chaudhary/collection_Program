import java.util.*;
public class Map_example {
    public static void main(String[] args) {
        // Using HashMap
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");
        map.put(2, "Orange"); // Replaces value of key 2

        System.out.println(map);           // {1=Apple, 2=Orange, 3=Mango}
        System.out.println(map.get(3));    // Mango
        System.out.println(map.containsKey(1));   // true
        System.out.println(map.containsValue("Banana")); // false (replaced)

        // Iterating using entrySet
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}


