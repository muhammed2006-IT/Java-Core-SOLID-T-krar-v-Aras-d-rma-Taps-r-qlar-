package task1;

public class PayPalPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("PayPal ilə ödənildi: " + amount + " AZN");
    }

    public static class PaymentProcessor implements PaymentMethod {
    //    private task1.CreditCardPayment creditCard = new task1.CreditCardPayment();
    //    private task1.PayPalPayment payPal = new task1.PayPalPayment();
    //
    //    public void processPayment(String type, double amount) {
    //        if (type.equals("CREDIT_CARD")) {
    //            creditCard.pay(amount);
    //        } else if (type.equals("PAYPAL")) {
    //            payPal.payWithPayPal(amount);
    //        } else {
    //            throw new IllegalArgumentException("Dəstəklənməyən ödəniş növü!");
    //        }
    // }

        private PaymentMethod paymentMethod;

        public  PaymentProcessor(PaymentMethod paymentMethod){
            this.paymentMethod=paymentMethod;
        }

        @Override
        public void pay(double amount){
            paymentMethod.pay(amount);
        }
    }

}
