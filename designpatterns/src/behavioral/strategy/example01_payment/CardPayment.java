package behavioral.strategy.example01_payment;

public class CardPayment implements PaymentMethod {
    @Override
    public void pay() {
        System.out.println("Payment done through Card");
    }
}
