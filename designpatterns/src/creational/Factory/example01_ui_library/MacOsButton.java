package creational.Factory.example01_ui_library;
//Concrete Product
 class MacOsButton implements Button{
    @Override
    public void onClick() {
        System.out.println("MacOS button clicked");
    }
}
