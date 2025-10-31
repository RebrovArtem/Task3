package Strategy;

public interface FillStrategy {
public void fill();
}
class ElectroFillStartegy implements FillStrategy{

    @Override
    public void fill() {
        System.out.println("Charge the battery");
    }
}
class StandartFillStrategy implements FillStrategy{

    @Override
    public void fill() {
        System.out.println("Fill up the tank");
    }
}