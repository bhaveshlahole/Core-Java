package com.oop.concepts;

public class AggregationRelation {
    public static void main(String[] args) {
        Order order = new Order(1001,"PBM",2,120);
        Customer cust = new Customer(10001,"Rahul","Kathora Naka",order);
        System.out.println("Customer Order is as:");
        System.out.println(order);
        System.out.println("Customer Order and Customer information:");
        System.out.println(cust);

    }
}

class Order
{
    private int ordId;
    private String foodName;
    private int foodQty;
    private int price;




    public Order(int ordId, String foodName, int foodQty, int price) {
        this.ordId = ordId;
        this.foodName = foodName;
        this.foodQty = foodQty;
        this.price = price;
    }

    @Override
    public String toString() {
        return "order[" +
                "ordId=" + ordId +
                ", foodName='" + foodName + '\'' +
                ", foodQty=" + foodQty +
                ", price=" + price +
                ']';
    }
}

class Customer
{
    private int custId;
    private String custName;
    private String custAddress;
   private Order order;

    public Customer(int custId, String custName, String custAddress, Order order) {
        this.custId = custId;
        this.custName = custName;
        this.custAddress = custAddress;
        this.order = order;
    }

    @Override
    public String toString() {
        return "Customer[" +
                "custId=" + custId +
                ", custName='" + custName + '\'' +
                ", custAddress='" + custAddress + '\'' +
                ", order=" + order +
                ']';
    }
}
