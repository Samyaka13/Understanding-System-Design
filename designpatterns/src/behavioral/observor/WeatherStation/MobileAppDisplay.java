package behavioral.observor.WeatherStation;

public class MobileAppDisplay implements Subscriber{
    private final String name;
    MobileAppDisplay(String name){
        this.name = name;
    }
    @Override
    public void getNotified(String s, int change) {
        System.out.println(name + s + change+ " happened");
    }
}
