package behavioral.observor.ECommerceInventory;

import java.util.ArrayList;
import java.util.List;

public class IphoneInventory implements Publisher{
    private final List<Subscriber> users;
    private boolean isStockAvailable;

    IphoneInventory(){
        this.users = new ArrayList<>();
    }
    @Override
    public void addSubscriber(Subscriber s) {
        users.add(s);
    }

    @Override
    public void deleteSubscriber(Subscriber s) {
        users.remove(s);
    }

    @Override
    public void notifySubscribers() {
        for(Subscriber s : users){
            s.getNotified(this);
        }
    }

    @Override
    public boolean isStockAvailable(){
        return this.isStockAvailable;
    }

    public void setStockAvailable(boolean isStockAvailable){
        this.isStockAvailable = isStockAvailable;
        if(isStockAvailable){
            notifySubscribers();
        }
    }
}
