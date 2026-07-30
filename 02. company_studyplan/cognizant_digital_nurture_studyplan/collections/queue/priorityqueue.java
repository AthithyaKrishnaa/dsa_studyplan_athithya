package collections.queue;

// PriorityQueue: 

import java.util.*;

class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        System.out.println("PriorityQueue :");
        System.out.println();
        // add
        pq.add(3);
        pq.add(2);
        pq.add(1);
        pq.add(4);
        pq.add(5);
        System.out.println("Add : "+pq);
        // remove
        pq.remove(1);
        System.out.println("Remove : "+pq);
        // search
        System.out.println("Search : "+pq.contains(4));
        // sort
        ArrayList<Integer> arr = new ArrayList<>(pq);
        Collections.sort(arr);
        System.out.println("Sorted : "+arr);
        // iterate
        PriorityQueue<Integer> temp = new PriorityQueue<>(pq);
        System.out.print("Iterate : ");
        while(!temp.isEmpty()){
            System.out.print(temp.poll()+" ");
        }
        System.out.println();
        // update
        System.out.println("Update: Not available");
        // access
        System.out.println("Access : "+pq.peek());
        // size
        System.out.println("Size : "+pq.size());
        // check empty
        System.out.println("Check empty : "+pq.isEmpty());
        // clear
        pq.clear();
        System.out.println("Clear : "+pq);
    }
}


