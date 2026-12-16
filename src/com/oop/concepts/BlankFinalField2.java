package com.oop.concepts;

public class BlankFinalField2 {
    public static void main(String[] args) {
        Car car = new Car("Bently",2024);
        System.out.println(car);
    }
}

class Engine
{
   private int horsePower;
    private String engineType;

    Engine(int horsePower,String engineType)
    {
        this.horsePower = horsePower;

        this.engineType = engineType;
    }

    @Override
    public String toString() {
        return "Engine[" +
                "horsePower=" + horsePower +
                ", engineType='" + engineType + '\'' +
                ']';
    }
}

class Car
{
    private String name;
   private  int modelYear;
   private final Engine engine;

   Car(String name, int modelYear)
   {
       this.name = name;
       this.modelYear = modelYear;
        this.engine = new Engine(1200,"Petrol");
   }

    @Override
    public String toString() {
        return "Car[" +
                "name='" + name + '\'' +
                ", modelYear='" + modelYear + '\'' +
                ", engine=" + engine +
                ']';
    }
}