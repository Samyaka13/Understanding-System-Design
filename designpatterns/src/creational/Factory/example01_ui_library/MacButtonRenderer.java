package creational.Factory.example01_ui_library;

//Concrete Creator
public class MacButtonRenderer  extends ButtonFactory{
    @Override
    protected Button renderer() {
        return new MacOsButton();
    }
}
