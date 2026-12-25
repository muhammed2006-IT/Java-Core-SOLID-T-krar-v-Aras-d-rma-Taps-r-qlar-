package task5;

public class Tesla extends Vehicle implements Electric{
    public Tesla(String brand) {
        super(brand);
    }

    @Override
    public void chargeBattery() {
        System.out.println(brand +" Tesla is charging.......");
    }

    @Override
    public void startEngine() {
        System.out.println(brand+" Tesla is starting......");
    }
}
