package Decorator;

public class Horoscope implements Service {
    private String name;
    double price;

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Horoscope(String name, double price){
        this.name = name;
        this.price = price;

    }
}
