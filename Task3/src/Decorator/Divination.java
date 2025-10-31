package Decorator;

public class Divination implements Service {
    private String name;
    private double price;
    public Divination(String name, double price){
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
