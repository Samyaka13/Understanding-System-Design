package behavioral.observor.ECommerceInventory;

public class User implements Subscriber{
    private final String name;
    User(String name){
        this.name = name;
    }

    @Override
    public void getNotified(Publisher iphoneInventory) {
        System.out.println(iphoneInventory.isStockAvailable());
    }
}
