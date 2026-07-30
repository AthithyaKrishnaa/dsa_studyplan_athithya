package collections.map;

// LinkedHashMap: 

import java.util.*;

class Main {
    public static void main(String[] args) {
        LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();
        System.out.println("LinkedHashMap :");
        System.out.println();
        // add
        hm.put('c',3);
        hm.put('b',2);
        hm.put('a',1);
        System.out.println("Add : "+hm);
        // remove
        hm.remove('b');
        System.out.println("Remove : "+hm);
        // search
        System.out.println("Search : "+hm.containsKey('a'));
        System.out.println("Search : "+hm.containsValue(1));
        // sort
        TreeMap<Character, Integer> tm = new TreeMap<>(hm);
        System.out.println("Sorted : "+tm);
        // iterate
        System.out.println("Iterate : ");
        for(Map.Entry<Character, Integer> e : hm.entrySet()){
            System.out.print(e.getKey()+" : "+e.getValue()+" ");
        }
        System.out.println();
        // update
        hm.put('a',11);
        System.out.println("Updated : "+hm);
        // access
        System.out.println("Access : "+hm.get('a'));
        // size
        System.out.println("Size : "+hm.size());
        // check empty
        System.out.println("Check empty : "+hm.isEmpty());
        // clear
        hm.clear();
        System.out.println("Clear : "+hm);
    }
}