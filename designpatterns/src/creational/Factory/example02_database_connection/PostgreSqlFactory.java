package creational.Factory.example02_database_connection;

public class PostgreSqlFactory extends DataBaseFactory{
    @Override
    protected Database connection() {
        return new PostgrSQL();
    }
}
