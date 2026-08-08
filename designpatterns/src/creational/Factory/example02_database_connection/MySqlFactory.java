package creational.Factory.example02_database_connection;

public class MySqlFactory extends DataBaseFactory{
    @Override
    protected Database connection() {
        return new Mysql();
    }
}
