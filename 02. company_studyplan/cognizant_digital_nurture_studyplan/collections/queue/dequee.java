package collections.queue;

// deque: 

import java.util.*;

class Main {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();
        System.out.println("Deque :");
        System.out.println();

        // add
        dq.addLast(3);
        dq.addLast(2);
        dq.addLast(1);
        dq.addFirst(4);
        dq.addFirst(5);
        System.out.println("Add : " + dq);

        // remove
        dq.removeFirst();
        System.out.println("Remove : " + dq);

        // search
        System.out.println("Search : " + dq.contains(2));

        // sort
        ArrayList<Integer> arr = new ArrayList<>(dq);
        Collections.sort(arr);
        System.out.println("Sorted : " + arr);

        // iterate
        System.out.print("Iterate : ");
        for (int num : dq) {
            System.out.print(num + " ");
        }
        System.out.println();

        // update
        System.out.println("Update : Not available");

        // access
        System.out.println("Access First : " + dq.peekFirst());
        System.out.println("Access Last : " + dq.peekLast());

        // size
        System.out.println("Size : " + dq.size());

        // check empty
        System.out.println("Check empty : " + dq.isEmpty());

        // clear
        dq.clear();
        System.out.println("Clear : " + dq);
    }
}