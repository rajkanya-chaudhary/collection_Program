import java.util.*;
public class HeterogeneousCollection {
    public static void main(String[] args) {
        /* 
        ArrayList list = new ArrayList();  // no generics → heterogeneous allowed

        list.add(101);        // Integer
        list.add("Hello");    // String
        list.add(99.99);      // Double
        list.add(true);       // Boolean
        list.add('A');        // Character

        // Print full list
        System.out.println(list);

        // Using normal for loop
       
       /* for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);  // get element at index i
            System.out.println(obj + " → " + obj.getClass().getSimpleName());
        }
            */

          ArrayList list = new ArrayList();
          list.add("dimpal");
          list.add("Aman");
          list.add(22);
          list.add(11);
          System.out.print("list number" + list);
          // applied add()
         list.add("riya");
         System.out.println(list);  
         // applied add(int index 1,"element")
         list.add(2,"Abhishek");
         System.out.println(list);
         // get(int index)
         list.get(2);
         System.out.println("Element at index 2 = " + list.get(0));
         list.remove(1);
         System.out.println("After remove (index) :" +list);
         System.out.println("Size: " + list.size());
         list.contains("dimapl");
         System.out.println("contains dimpal " + list.contains("dimpal"));
         System.out.println("Is Empty? " + list.isEmpty());
         list.clear();
         System.out.println("After clear : " + list);
         System.out.println("Is Empty After clear ? " + list.isEmpty());
  




    }
}

