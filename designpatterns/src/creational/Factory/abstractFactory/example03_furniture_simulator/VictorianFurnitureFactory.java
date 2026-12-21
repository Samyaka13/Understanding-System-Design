package creational.Factory.abstractFactory.example03_furniture_simulator;

public class VictorianFurnitureFactory implements FurnitureFactory{
    @Override
    public Chair getChair() {
        return new VictorianChair();
    }

    @Override
    public Sofa getSofa() {
        return new VicotrianSofa();
    }

    @Override
    public Table getTable() {
        return null;
    }


}
