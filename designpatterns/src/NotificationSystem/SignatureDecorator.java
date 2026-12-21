package NotificationSystem;

public class SignatureDecorator extends NotificationDecorator{

    SignatureDecorator(INotification iNotification){
        super(iNotification);
    }

    @Override
    public String getContent() {
        return iNotification + "Signature";
    }
}
