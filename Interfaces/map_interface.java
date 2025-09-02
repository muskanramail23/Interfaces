package Interfaces;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class map_interface {
    public static void main(String[] args) {
      // Map<Integer,String> map = new HashMap<>();
       // Map<Integer,String> map = new LinkedHashMap<>();
        Map<Integer,String> map = new TreeMap<>(); // sorting is in according to keys
       map.put(3,"Aman");
       map.put(1,"Raman");
       map.put(2,"Chaman");
        System.out.println(map);
        System.out.println(map.get(2));
        System.out.println(map.containsKey(4));
        System.out.println(map.containsValue("Aman"));
        //iterating over keys
        for (var i :map.keySet()){
            System.out.println(i);
        }
        //iterating over the keys ,values mapping
        for(var e : map.entrySet()){
            System.out.println(e);
        }
    }
}
