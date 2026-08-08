package creational.Factory.example02_database_connection;

 abstract class DataBaseFactory {
    protected abstract Database connection();

    public void success(String id){
        Database db = connection();
        db.connect(id);
    }
}
