package creational.Factory.example01_ui_library;

//This is the creator
public abstract class ButtonFactory {
    protected abstract Button renderer();

    public void PainButtonOnUi() {
        System.out.println("BTN RENDERED ON UI");
        Button btn = renderer();
        btn.onClick();
    }

}