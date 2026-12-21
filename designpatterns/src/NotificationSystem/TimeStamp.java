package NotificationSystem;

public class TimeStamp extends NotificationDecorator{

    TimeStamp(INotification iNotification){
        super(iNotification);
    }
    @Override
    public String getContent() {
        return iNotification.getContent() + "12:00";
    }
}
