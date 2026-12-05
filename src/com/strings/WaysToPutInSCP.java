package com.strings;

public class WaysToPutInSCP {
    public static void main(String[] args) {

        String s1 = "James Gosling";
        String s2 = new String("James Gosling").intern();
        String s3 = String.valueOf("James Gosling");
        String s4 = "James " + "Gosling";

        System.out.println(s1==s2);
        System.out.println(s1==s3);
        System.out.println(s1==s4);
    }

}
