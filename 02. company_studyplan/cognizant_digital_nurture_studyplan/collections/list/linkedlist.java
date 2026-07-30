package collections.list;
// Linked List: 

import java.util.*;

class linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> arr = new LinkedList<>();
        System.out.println("Linked List :");
        System.out.println();
        // add
        arr.add(3);
        arr.add(2);
        arr.add(1);
        System.out.println("Add : "+arr);
        // remove
        arr.remove(1);
        System.out.println("Remove : "+arr);
        // search
        System.out.println("Search : "+arr.contains(1));
        // sort
        Collections.sort(arr);
        System.out.println("Sorted : "+arr);
        // iterate
        System.out.println("Iterate : ");
        for(int num : arr){
            System.out.print(num+" ");
        }
        System.out.println();
        // update
        arr.set(1,33);
        System.out.println("Updated : "+arr);
        // access
        System.out.println("Access : "+arr.get(1));
        // size
        System.out.println("Size : "+arr.size());
        // check empty
        System.out.println("Check empty : "+arr.isEmpty());
        // clear
        arr.clear();
        System.out.println("Clear : "+arr);
    }
}