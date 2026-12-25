package task10;

public class ScientificCalculator extends Calculator {

    @Override
    public int add(int a, int b) {
        int result = a + b;
        System.out.println("Result: " + result);
        return result;
    }
}
