package creational.Factory.example01_ui_library;
//Concrete Creator
public class WindowsButtonRenderer extends ButtonFactory{
    @Override
    protected Button renderer() {
        return new WindowsButton();
    }
}
