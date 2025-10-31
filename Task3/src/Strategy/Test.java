package Strategy;

public class Test {
    public static void main(String[] args) {
        Auto evolute = new ElectroCar();
        Auto kia = new StandartCar();


        evolute.gas();
        evolute.fill();
        kia.stop();
        kia.fill();
    }
}
