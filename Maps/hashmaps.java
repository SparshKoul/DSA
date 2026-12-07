 package Maps;

import java.util.LinkedHashMap;
import java.util.TreeMap;

// import java.util.HashMap;

// public class hashmaps {
//     public static void main(String[] args) {

//         // getOrDefault(key, defaultValue) returns the existing
//         // value if the key is present; otherwise, it returns the default you specify.

//         int[] arr = { 1, 2, 2, 3, 1, 2 };

//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int num : arr) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         System.out.println(map);

//         // looping through hashmap
//         // key
//         HashMap<String, Integer> cont = new HashMap<>();
//         cont.put("apple", 10);
//         cont.put("apple2", 20);
//         cont.put("apple3", 30);
//         cont.put("apple4", 40);
//         cont.put("apple5", 50);
//         for (String key : cont.keySet()) {
//             int val = cont.get(key);
//             System.out.println(key + " " + val);

//         }

//         //for(String x : cont.values()){
//         //}

//         // looping through entry
//         for (var entry : cont.entrySet()) {
//             System.out.println(entry.getKey() + " : " + entry.getValue());
//         }

        

//     }

// }







//TREE MAP: A TreeMap stores data as key-value pairs, just like a HashMap, but sorts entries by their keys.


// public class hashmaps {

//     public static void main(String[] args) {
//         TreeMap<Integer, String> map = new TreeMap<>();

//         map.put(30, "Apple");
//         map.put(10, "Mango");
//         map.put(20, "Banana");

//         System.out.println(map);
//         for(int x :map.keySet()){
//             System.out.println(x+" "+ map.get(x));
//         }


//         for(var entry : map.entrySet()){
//             System.out.println(entry.getKey()+" "+ entry.getValue());
//         }


//         //firstKey() — smallest key
//         //lastKey() — largest key
//         //higherKey(key) — strictly greater
//         //lowerKey(key) — strictly smaller
//         //ceilingKey(key) — greater than or equal
//         //floorKey(key) — less than or equal



//     }


    
// }





//linked hashmap


public class hashmaps {
    public static void main(String[] args) {
        //A LinkedHashMap stores key-value pairs like a HashMap, but it also maintains insertion order by default.

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(30, "Apple");
        map.put(10, "Mango");
        map.put(20, "Banana");

        System.out.println(map);



        //What happens when you insert a duplicate key?
        map.put(20, "Orange");

        System.out.println(map);

        //{10=Apple, 20=Orange, 30=Banana} : value changes but key remins at originla pos.




    
    }

    
}