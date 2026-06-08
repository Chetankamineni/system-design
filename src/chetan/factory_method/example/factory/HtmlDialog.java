package chetan.factory_method.example.factory;

import chetan.factory_method.example.buttons.Button;
import chetan.factory_method.example.buttons.HtmlButton;

public class HtmlDialog extends Dialog {
    @Override
    public Button createButton() {
        return new HtmlButton();
    }

}
