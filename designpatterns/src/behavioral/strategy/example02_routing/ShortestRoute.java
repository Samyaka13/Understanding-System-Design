package behavioral.strategy.example02_routing;

public class ShortestRoute implements Route{
    @Override
    public void routing() {
        System.out.println("Choose the Shortest route");
    }
}
