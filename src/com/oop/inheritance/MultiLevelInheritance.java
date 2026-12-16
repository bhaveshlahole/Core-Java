package com.oop.inheritance;

public class MultiLevelInheritance
{
    public static void main(String[] args) {
        SportCar sportcar = new SportCar(2025,"BMW",4,250);
        sportcar.displayVehicalDetail();
        sportcar.displaySportCarDetail();
        sportcar.displayCarDetail();

        Car car = new Car(2026,"Audi",2);
        car.displayCarDetail();
        car.displayVehicalDetail();
    }
}
class Vehical
{
    protected int modalYear;
    protected String brand;
    Vehical(int modalYear,String brand)
    {
        this.modalYear = modalYear;
        this.brand = brand;
    }

    public void displayVehicalDetail()
    {
        System.out.println("----------------Vehical Detail---------------");
        System.out.println("model Year "+modalYear);
        System.out.println("Brand Name : "+brand);
    }
}
class Car extends Vehical
{
    protected int noOfDoor;
    Car(int modalYear,String brand,int noOfDoor)
    {
        super(modalYear,brand);
        this.noOfDoor = noOfDoor;
    }

    public void displayCarDetail()
    {
        System.out.println("------------- Car Detail ---------------------------");
        System.out.println("Number of Doors are : "+noOfDoor);
    }
}

class SportCar extends Car
{
    protected int speed;
    SportCar(int modalYear,String brand,int noOfDoor,int speed)
    {
        super(modalYear,brand,noOfDoor);
        this.speed = speed;
    }

    public void displaySportCarDetail()
    {
        System.out.println("-------------- Sport Car ------------------");
        System.out.println("Speed of Sport Car is : "+speed);
    }
}
