package behavioral.strategy.example01_payment;

public class PaymentProcessor {
    PaymentMethod payment ;
    PaymentProcessor(PaymentMethod payment){
        this.payment = payment;
    }
    public void execute(){
        payment.pay();
    }
}
