import java.util.ArrayList;
import java.util.List;

public class Arraylist_program {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(22);
        list.add(11);
        list.add(99);
        list.add(77);
        System.out.println(list);
        for(int i = 0;i<list.size();i++)
        {
            System.out.println("The element is " + list.get(i));
        }
        // second type  we are Iterate the element 
        for(Integer elemnet:list)
        {
            System.out.println("for each element is " + elemnet);
        }
        list.clear();
        System.out.println("all element remove = " + list);

    }
}
