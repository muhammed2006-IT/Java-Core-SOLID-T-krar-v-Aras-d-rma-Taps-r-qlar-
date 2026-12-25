package task1;

public class CreditCardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Kredit kartı ilə ödənildi: " + amount + " AZN");
    }

}
