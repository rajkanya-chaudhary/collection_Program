import java.util.HashSet;

public class Hashset_example {
    public static void main(String[] args) {
      /*   HashSet<String> set = new HashSet<>();
        set.add("dimpal");
        set.add("aman");
        set.add("Annu");
        System.out.println(set);
        */
        // hashset store hetrogenouse type data
        HashSet set = new HashSet();
        set.add("dimpal");
        set.add(123);
        set.add(1.23);
        set.add(true);
        System.out.println(set);

    }
}
