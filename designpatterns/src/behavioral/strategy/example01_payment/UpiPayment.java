package behavioral.strategy.example01_payment;

public class UpiPayment implements PaymentMethod{
    private  final int upiId;
    UpiPayment(int upiId){
        this.upiId = upiId;
    }
    @Override
    public void pay() {
        System.out.println("Payment done through UPI using the UPI id " + upiId);
    }
}
