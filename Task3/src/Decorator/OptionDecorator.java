package Decorator;

public class OptionDecorator implements Service{
    private Service service;
    private String name;
    private double price;

    public OptionDecorator(Service service, String name, double price) {
        this.service = service;
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return this.price + service.getPrice();
    }

    @Override
    public String getName() {
        return this.name + service.getName();
    }
}
