package behavioral.strategy.example02_routing;

public class Main {
    public static void main(String[] args) {
        NavigationSystem sceniceRoute = new NavigationSystem(new ScenicRoute());
        NavigationSystem fastesRoute = new NavigationSystem(new FastestRoute());
        NavigationSystem shortestRoute = new NavigationSystem(new ShortestRoute());
    }
}
