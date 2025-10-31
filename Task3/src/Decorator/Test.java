package Decorator;

public class Test {
    public static void main(String[] args) {
        Service taro = new Divination("Taro", 5000);
        Service chakra = new Chakra(taro);

        System.out.println(chakra.getPrice());
    }
}
