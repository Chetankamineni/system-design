package chetan.factory_method.example;

import chetan.factory_method.example.factory.Dialog;
import chetan.factory_method.example.factory.HtmlDialog;
import chetan.factory_method.example.factory.WindowsDialog;

public class Demo {
    private static Dialog dialog;

    public static void main(String[] args) {
        configure();
        runBusinessLogic();
    }

    static void configure() {
        dialog = new HtmlDialog();
    }

    static void runBusinessLogic() {
        dialog.renderWindow();
    }
}
