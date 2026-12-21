package behavioral.observor.ECommerceInventory;

public interface Publisher {
    void addSubscriber(Subscriber s);
    void deleteSubscriber(Subscriber s);
    void notifySubscribers();
    boolean isStockAvailable();

}
