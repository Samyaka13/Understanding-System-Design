package creational.Factory.example01_ui_library;

public class Main {
    static void main(String[] args) {
        Button btn3  = new MacOsButton();
        ButtonFactory btn = new MacButtonRenderer();
        ButtonFactory btn2 = new WindowsButtonRenderer();
        btn.PainButtonOnUi();
        btn2.PainButtonOnUi();
    }
}
