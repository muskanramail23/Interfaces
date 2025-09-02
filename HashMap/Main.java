package HashMap;

import java.util.HashMap;
import java.util.Map;

public class Main {
    static void HashMapMethods(){
        //syntax
        HashMap<String,Integer> map = new HashMap<>();

        //adding elements
        map.put("Akash",21);
        map.put("Yash",16);
        map.put("Lav",17);
        map.put("Rishika",19);
        map.put("Harry",18);

        //Getting value of a key from hashmap
        System.out.println(map.get("Yash")); // ans = 16
        System.out.println(map.get("Rahul")); // ans = null

        //changing and updating value of a key in the hashmap
        map.put("Akash",25);
        System.out.println(map.get("Akash"));

        //removing a pair from the HashMap
        System.out.println(map.remove("Yash"));

        //checking if the key exists in the map
        System.out.println(map.containsKey("Akash"));
        System.out.println(map.containsKey("Rahul"));

        //Adding a new entry only if the new key does not exist already
        if(!map.containsKey("Yash")) {
            map.put("Yash", 30);
        }
        // or
        map.putIfAbsent("Yashika",30); // will  enter
        map.putIfAbsent("Yash",30);  //will not enter

        //get all keys in the Hashmap
        System.out.println(map.keySet());

        //get all values in the hashmap
        System.out.println(map.values());

        //get all entries in the hashmap
        System.out.println(map.entrySet());

        //traversing all the entries of hashmap - multiple methods
        for(String key  : map.keySet()){
            System.out.printf("Age of %s is %d\n", key,map.get(key));
        }
        System.out.println();
        //or
        for(Map.Entry<String,Integer> e :map.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
        System.out.println();
        //or
        for(var e :map.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
        System.out.println();
    }
    public static void main(String[] args) {
        HashMapMethods();
    }
}
