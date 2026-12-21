package creational.Factory.abstractFactory.example03_furniture_simulator;

public class ModernFurnitureFactory implements FurnitureFactory {
    @Override
    public Sofa getSofa() {
        return new ModernSofa();
    }

    @Override
    public Chair getChair() {
        return new ModernChair();
    }

    @Override
    public Table getTable(){
        return new ModernTable();
    }
}
