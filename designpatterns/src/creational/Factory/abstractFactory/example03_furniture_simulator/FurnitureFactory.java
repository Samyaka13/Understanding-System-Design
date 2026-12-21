package creational.Factory.abstractFactory.example03_furniture_simulator;

public interface FurnitureFactory {
    Chair getChair();
    Sofa getSofa();
    Table getTable();
}
