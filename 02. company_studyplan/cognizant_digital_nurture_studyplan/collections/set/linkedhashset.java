package collections.set;

// LinkedHashSet: 

import java.util.*;

class Main {
    public static void main(String[] args) {
        LinkedHashSet<Integer> hs = new LinkedHashSet<>();
        System.out.println("LinkedHashSet :");
        System.out.println();
        // add
        hs.add(3);
        hs.add(2);
        hs.add(1);
        hs.add(1);
        System.out.println("Add : "+hs);
        // remove
        hs.remove(2);
        System.out.println("Remove : "+hs);
        // search
        System.out.println("Search : "+hs.contains(1));
        // sort
        TreeSet<Integer> ts = new TreeSet<>(hs);
        System.out.println("Sorted : "+ts);
        // iterate
        System.out.println("Iterate : ");
        for(int num : hs){
            System.out.print(num+" ");
        }
        System.out.println();
        // update
        System.out.println("Update: Not available");
        // access
        System.out.println("Access: Not available");
        // size
        System.out.println("Size : "+hs.size());
        // check empty
        System.out.println("Check empty : "+hs.isEmpty());
        // clear
        hs.clear();
        System.out.println("Clear : "+hs);
    }
}