package com.strings;

public class MethodsOfString {
    public static void main(String[] args) {
        String str = " ";
        // str.length();
        System.out.println("length includes the spaces :"+str.length());
        // isEmpty();
        System.out.println("isempty() : when no space if space not isEmpty : "+str.isEmpty());
        // isBlank();
        System.out.println("isBlank() : doest count blank spaces : "+str.isBlank());

        String name = " java   ";
        // length()
        System.out.println("length of String is : " + name.length());

        // trim();
        name.trim();
        System.out.println(name.length());
        System.out.println(name.trim().length());
        // toUpperCase();
        name.toUpperCase();
        System.out.println("toUpperCase() : "+name.toUpperCase());
        // toLowerCase();
        System.out.println("toLowerCase() : "+name.toLowerCase());

        //  Substring(start index, end index);
        // start index inclusive end index exclusive

        String s1 = "java is amazing language";
        System.out.println(s1.substring(0,15));

        // contains("String");
        System.out.println("Check the word is available or not : "+s1.contains("java"));

        // valueOf(variable);
        // used to convert any data type into string

        int num = 5123;
        String strn = String.valueOf(num);
        System.out.println("num converted to string and String contacted : " + strn + 1);

        // startsWith("String")
        System.out.println("Check the String Start with provided string : "+ s1.startsWith("java"));

        // endsWith("String");

        System.out.println("Ends with the specific String : " + s1.endsWith("amazing"));

        // toCharArray();
        String stng = "Write once";
         char [] arr = stng.toCharArray();

         // printing the char array
        for(char ch : arr)
        {
            System.out.println("Value of char array : "+ ch);
        }

        // split(String regex);
        // use to split the word with reference to specific delimeter
        String s4 = "my, name, is , love, babbar";
        String [] words =  s4.split(",");
        for(String s : words)
        {
            System.out.println(s);
        }

        //replace(char oldChar , char newChar);
        // replacing the character old to new
        String s5 = "java is popular language";
        s5 =s5.replace('j','J');
        System.out.println(s5);

    }

}
