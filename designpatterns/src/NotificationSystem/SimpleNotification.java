package NotificationSystem;

public class SimpleNotification implements  INotification{
    private String text;

    @Override
    public String getContent() {
        return text;
    }
}
