package behavioral.observor.WeatherStation;

public class Main {
    static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        MobileAppDisplay m1 = new MobileAppDisplay("Samyak");
        NewsStationTicker n1 = new NewsStationTicker("NEWS 24");
        weatherStation.addSubscriber(m1);
        weatherStation.addSubscriber(n1);
        weatherStation.trackTemperatureChange(20);
        weatherStation.trackTemperatureChange(0);
        weatherStation.trackTemperatureChange(2);
    }
}
