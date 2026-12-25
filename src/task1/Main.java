package task1;

public class Main {
    public static void main(String[] args) {

        PayPalPayment.PaymentProcessor paymentProcessor=new PayPalPayment.PaymentProcessor(new CreditCardPayment());
        paymentProcessor.pay(100);


    }
}
