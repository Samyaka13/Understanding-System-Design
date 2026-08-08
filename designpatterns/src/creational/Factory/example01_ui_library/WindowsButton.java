package creational.Factory.example01_ui_library;
//Concrete Products
class WindowsButton implements Button{
    @Override
    public void onClick() {
        System.out.println("Windows button clicked");
    }
}
