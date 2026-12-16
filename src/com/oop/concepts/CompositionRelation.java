package com.oop.concepts;

public class CompositionRelation {
    public static void main(String[] args) {
        Cars car = new Cars("Mahindra",1500);
        System.out.println(car);
    }
}

class CarEngine
{
    private int hoursePower;
    private String engType;

    public CarEngine(int hoursePower, String engType) {
        this.hoursePower = hoursePower;
        this.engType = engType;
    }

    @Override
    public String toString() {
        return "CarEngine[" +
                "hoursePower=" + hoursePower +
                ", engType='" + engType + '\'' +
                ']';
    }
}

class Cars
{
    private String model;
    private int price;
    private final CarEngine engine;

    public Cars( String model, int price) {

        this.model = model;
        this.price = price;
        this.engine = new CarEngine(1200,"Petrol");
    }

    @Override
    public String toString() {
        return "Cars[" +
                "model='" + model + '\'' +
                ", price=" + price +
                ", engine=" + engine +
                ']';
    }
}