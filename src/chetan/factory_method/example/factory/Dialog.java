//Base creator

package chetan.factory_method.example.factory;

import chetan.factory_method.example.buttons.Button;

public abstract class Dialog {

    public void renderWindow() {
        // ...... other code .....
        Button okButton = createButton();
        okButton.render();
    }

    public abstract Button createButton();
}
