package behavioral.observor.WeatherStation;



import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements  Publisher{
    private final List<Subscriber> subscriberList;
    private int change;
    WeatherStation(){
        this.subscriberList = new ArrayList<>();
    }

    @Override
    public void addSubscriber(Subscriber s) {
        subscriberList.add(s);
    }

    @Override
    public void deleteSubscriber(Subscriber s) {
        subscriberList.remove(s);
    }

    @Override
    public void notifySubscribers() {
        for(Subscriber s : subscriberList){
            s.getNotified("Temperature change of ",change);
        }
    }

    public void trackTemperatureChange(int change){
        this.change = change;
        if(change != 0){
            notifySubscribers();
        }
    }
}
