package com.strings;

import javax.xml.transform.stream.StreamSource;
import java.util.function.DoubleToIntFunction;

public class EqualOPerator {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";

        System.out.println(s1==s2); // true

        String s3 = "Java";
        String s4 = "java";

        System.out.println("Scp both string are equal using == operator : " + s3==s4); // false

        System.out.println("Both Strings content are equal using .equals() method : "+s1.equals(s2)); // true

        System.out.println("Both String are same but Case are not equal  case sensitive: " + s3.equals(s4)); // false

        System.out.println(s3.equalsIgnoreCase(s4) +" Equals ignore case here "); // true



    }
}
