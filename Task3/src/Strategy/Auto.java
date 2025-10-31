package Strategy;

public class Auto {
    FillStrategy fillStrategy;
    public Auto(FillStrategy fillStrategy){
        this.fillStrategy = fillStrategy;
    }
    public void gas(){
        System.out.println("Drive");
    }
    public void stop(){
        System.out.println("Stop");
    }
    public void fill(){
        fillStrategy.fill();
    }
}

class ElectroCar extends Auto{
    public ElectroCar(){
        super(new ElectroFillStartegy());
    }

}
class StandartCar extends Auto{
    public StandartCar(){
        super(new StandartFillStrategy());
    }
}
