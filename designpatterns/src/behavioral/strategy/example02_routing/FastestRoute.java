package behavioral.strategy.example02_routing;

public class FastestRoute implements Route{
    @Override
    public void routing() {
        System.out.println("Choose the fastest route");
    }
}
