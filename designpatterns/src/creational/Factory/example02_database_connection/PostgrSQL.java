package creational.Factory.example02_database_connection;

public class PostgrSQL implements Database{
    @Override
    public void connect(String dbId) {
        System.out.println("Your PostgreSql DB connected with DbId " + dbId);

    }
}
