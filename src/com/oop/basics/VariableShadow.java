package com.oop.basics;

public class VariableShadow {

    public static void main(String[] args) {
        VarShadows obj = new VarShadows();
        obj.displayShadow(201);
    }
}
class VarShadows
{
   private int rollNo = 101;
  private String name = "Ravi";
  public static String collageName = "NIT";

  public void displayShadow(int rollNo)
  {

      String name = "Kishan Kumar";
      String collegeName = "VIT";

      System.out.println("Initialized variable : "+rollNo);
      System.out.println("Shadow Variable by method : "+name);
      System.out.println("Shadow Variable by Method : "+collegeName);
  }
}