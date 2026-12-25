package task1;

public class CryptoPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Crypto ilə ödənildi: " + amount + " AZN");
    }
}
