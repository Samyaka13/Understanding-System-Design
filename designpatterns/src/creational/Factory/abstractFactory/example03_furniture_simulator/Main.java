package creational.Factory.abstractFactory.example03_furniture_simulator;

public class Main {
    static void main(String[] args) {
        FurnitureFactory f1 = new ModernFurnitureFactory();
        Sofa mySofa = f1.getSofa();
        mySofa.infoOfSofa();
        Chair myChair = f1.getChair();
        myChair.infoOfChair();
        FurnitureFactory f2 = new VictorianFurnitureFactory();
        mySofa = f2.getSofa();
        myChair = f2.getChair();
        mySofa.infoOfSofa();
        Table myTable = f1.getTable();
        myTable.infoOfTable();
    }
}
