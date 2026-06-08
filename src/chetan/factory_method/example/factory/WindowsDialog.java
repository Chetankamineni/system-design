package chetan.factory_method.example.factory;

import chetan.factory_method.example.buttons.Button;
import chetan.factory_method.example.buttons.WindowsButton;

public class WindowsDialog extends Dialog {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

}
