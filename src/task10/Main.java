package task10;

public class Main {
    public static void main(String[] args) {

        Calculator calculator=new Calculator();
        System.out.println(calculator.add(3, 5));

        System.out.println("------------");

        Calculator calculator1=new ScientificCalculator();
        calculator1.add(3,5);



        //Overloading — compile-time polimorfizm;
        //Overriding — runtime polimorfizm.

    }
}
