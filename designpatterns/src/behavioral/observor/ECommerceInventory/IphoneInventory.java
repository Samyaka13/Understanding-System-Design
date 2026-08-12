package behavioral.observor.ECommerceInventory;

import java.util.ArrayList;
import java.util.List;

public class IphoneInventory implements Publisher{
    private List<Subscriber> users;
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
            s.getNotified("IPhone",isStockAvailable);
        }
    }

    public void setStockAvailable(boolean isStockAvailable){
        this.isStockAvailable = isStockAvailable;
        if(isStockAvailable){
            notifySubscribers();
        }
    }
}
