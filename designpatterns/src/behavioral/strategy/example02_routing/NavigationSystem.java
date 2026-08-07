package behavioral.strategy.example02_routing;

public class NavigationSystem {
    private final Route route;
    NavigationSystem(Route route){
        this.route = route;
    }

    public void enable(){
        route.routing();
    }
}
