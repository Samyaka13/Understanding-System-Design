package behavioral.observor.ECommerceInventory;

public class Main {
    static void main(String[] args) {
        Subscriber subscriber = new User("Samyak");
        IphoneInventory iphoneInventory = new IphoneInventory();
        Subscriber subscriber1 = new User("Testing");
        iphoneInventory.addSubscriber(subscriber);
        iphoneInventory.addSubscriber(subscriber1);
        iphoneInventory.deleteSubscriber(subscriber);
        iphoneInventory.setStockAvailable(true);




    }



}
