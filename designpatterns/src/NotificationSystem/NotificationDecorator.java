package NotificationSystem;

public abstract class NotificationDecorator implements INotification {
    protected final INotification iNotification;
    NotificationDecorator(INotification iNotification){
        this.iNotification = iNotification;
    }
}
