package behavioral.strategy.example01_payment;

public class PaymentProcessor {
   private final PaymentMethod payment ;
    PaymentProcessor(PaymentMethod payment){
        this.payment = payment;
    }
    public void execute(){
        payment.pay();
    }
}
