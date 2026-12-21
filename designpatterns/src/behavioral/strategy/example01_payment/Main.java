package behavioral.strategy.example01_payment;

public class Main {
    static void main(String[] args) {
        PaymentMethod pay1 = new UpiPayment(23);
        PaymentMethod pay2 = new CardPayment();
        PaymentMethod pay3 = new CashPayment();

        PaymentProcessor payment1 = new PaymentProcessor(pay1);
        PaymentProcessor payment2 = new PaymentProcessor(pay2);
        PaymentProcessor payment3 = new PaymentProcessor(pay3);
        payment1.execute();
        payment2.execute();
        payment3.execute();
    }
}
