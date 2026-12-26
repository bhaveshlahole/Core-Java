package com.collections.queue.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueDemo1 {
    public static void main(String[] args) {

        // Priority Queue
        PriorityQueue<Object> pq = new PriorityQueue<>();
        pq.add("Orange");
        pq.add("Apple");
        pq.add("Mango");
        pq.add("Guava");
        pq.add("Graphs");

        // Printing the Priority Queue

        System.out.println(pq);
    }
}
