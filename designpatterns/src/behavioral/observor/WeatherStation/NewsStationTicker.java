package behavioral.observor.WeatherStation;

public class NewsStationTicker implements Subscriber{
    private final String name;
    NewsStationTicker(String name){
        this.name = name;
    }
    @Override
    public void getNotified(String s, int change) {
        System.out.println(name + s + change+ " happened");
    }
}
