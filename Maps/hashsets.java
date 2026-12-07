package Maps;
import java.lang.reflect.Method;
import java.util.*;
public class hashsets {

    public static void main(String[] args) {
        // HashSet is a collection that contains no duplicate elements and has no guaranteed order of iteration.

        HashSet<String> set = new HashSet<>();
        set.add("Alice");
        set.add("Bob");
        set.add("Charlie");
        set.add("Alice"); // This will not be added as it's a duplicate

        System.out.println(set);    


        //looping
        for (String name : set) {
            System.out.println(name);
        }



        //tree set
        // TreeSet is a collection that contains no duplicate elements and sorts the elements in natural order (or by a specified comparator).
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(8);
        treeSet.add(5); // This will not be added as it's a duplicate

        System.out.println(treeSet); // Output: [2, 5, 8]

        //fxns
        //contains
        System.out.println(treeSet.contains(5)); // Output: true
        System.out.println(treeSet.first()); // Output: 2
        System.out.println(treeSet.last()); // Output: 8
        System.out.println(treeSet.size()); // Output: 3
        System.out.println(treeSet.isEmpty()); // Output: false
        //treeSet.clear();
        //System.out.println(treeSet.isEmpty()); // Output: true



        //methods
        //  Method	Meaning	Result
        //  higher(3)	-> Returns the least element in this set strictly greater than the given element, or null if there is no such element.
         //  lower(3)	 -> Returns the greatest element in this set strictly less than the given element, or null if there is no such element.
         //  ceiling(3)	 -> Returns the least element in this set greater than or equal to the given element, or null if there is no such element.
         //  floor(3)    -> Returns the greatest element in this set less than or equal to the given element, or null if there is no such element.






         //reverse order
            TreeSet<Integer> reverseSet = new TreeSet<>(Collections.reverseOrder());
            reverseSet.add(5);
            reverseSet.add(2);
            reverseSet.add(8);

            System.out.println(reverseSet); // Output: [8, 5, 2]






            //looping

            for (int num : treeSet) {
                System.out.println(num);
            }
            //2 5 8
            for (int num : reverseSet) {
                System.out.println(num);
            }
            //8 5 2
            for (var entry : reverseSet) {
                System.out.println(entry);
            }
            //8 5 2



            //For reverse iteration with a naturally ordered set:
            for(int x: treeSet.descendingSet()){
                System.out.println(x);
            }
            //8 5 2









            //LinkedHashSet is a collection that contains no duplicate elements and maintains the insertion order of elements.
            LinkedHashSet<String> linkedSet = new LinkedHashSet<>();
            linkedSet.add("Alice");
            linkedSet.add("Bob");
            linkedSet.add("Charlie");

            
    }
    
}
