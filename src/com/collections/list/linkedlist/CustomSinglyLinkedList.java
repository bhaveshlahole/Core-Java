package com.collections.list.linkedlist;

public class CustomSinglyLinkedList {
    private static class Node
    {
        int item;
        Node next;

        public Node(int item)
        {
            this.item = item;
            this.next = null;
        }
    }
    public static void main(String[] args) {



        Node n1 = new Node(80);
        Node n2 = new Node(20);
        Node n3 = new Node(10);
        Node n4 = new Node(40);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        System.out.println(n1.item);
        System.out.println(n2.item);
        System.out.println(n1.next.next.item);
        System.out.println(n1.next.next.next.item);
    }
}
