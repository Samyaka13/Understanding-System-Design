package creational.Factory.example02_database_connection;

public class Main {
    static void main(String[] args) {
        DataBaseFactory db1 = new MySqlFactory();
        DataBaseFactory db2 = new PostgreSqlFactory();
        db1.success("3456");
        db2.success("3434sda5");
    }
}
