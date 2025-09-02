package Interfaces;

import java.util.*;

public class Queue_Interface {
    static void DequeueExamples(){
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(2);
        dq.addFirst(4);
        dq.addLast(3);
        dq.addLast(8);
        System.out.println(dq);
    }
    static void priorityQueueExample(){
       // PriorityQueue<Integer> pq = new PriorityQueue<>(); //min pq
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq.peek()); // 5- the smallest element has the highest priority queue
        System.out.println(pq); // Gurantee = topmost priority  of the element will be processes first rather order have no gurantee
        System.out.println(pq.poll());
        System.out.println(pq);
    }
    static void queueExample(){
        LinkedList<Integer> q  = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        System.out.println(q);
        System.out.println(q.peek()); // 1
        System.out.println(q.poll()); // 1 removed
        System.out.println(q.peek()); //2
        System.out.println(q.size());
    }
    public static void main(String[] args) {
        //queueExample();
        //priorityQueueExample();
        DequeueExamples();
    }
}
