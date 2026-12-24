package com.collections.list.linkedlist;

import java.util.LinkedList;

public class DoublyLinkedList {
    public static void main(String[] args) {
        LinkedList<String> linklst = new LinkedList<>();
        linklst.addFirst("java");
        linklst.add("Technology");
        linklst.add("Write Once");
        linklst.add("Read Anywhere");

        System.out.println(linklst);
    }
}
