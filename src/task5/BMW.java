package task5;

public class BMW extends Vehicle{
    public BMW(String brand) {
        super(brand);
    }

    @Override
    public void startEngine() {
        System.out.println(brand+" BMW is starting......");
    }
}
