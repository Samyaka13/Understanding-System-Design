package creational.Factory.example02_database_connection;

public class Mysql implements Database{
    @Override
    public void connect(String dbId) {
        System.out.println("Your Mysql DB connected with DbId " + dbId);
    }
}
