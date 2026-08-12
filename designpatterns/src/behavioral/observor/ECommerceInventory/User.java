package behavioral.observor.ECommerceInventory;

public class User implements Subscriber{
    private String name;
    User(String name){
        this.name = name;
    }

    @Override
    public void getNotified(String s, boolean inStock) {
        System.out.println(name +" " + s + " in Stock : " + inStock);
    }
}
