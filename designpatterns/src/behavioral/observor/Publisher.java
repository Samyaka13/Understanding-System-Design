package behavioral.observor;

public interface Publisher {
    void addSubscriber(Subscriber s);
    void deleteSubscriber(Subscriber s);
    void notifySubscribers();

}
