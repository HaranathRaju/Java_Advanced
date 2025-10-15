import java.util.*;

@FunctionalInterface
interface ClickListener {
    void onClick();
}

class Button {
    private ClickListener listener;

    public void setOnClickListener(ClickListener listener) {
        this.listener = listener;
    }

    public void click() {
        if (listener != null) {
            listener.onClick();
        }
    }
}

public class ButtonClickSimulation {
    public static void main(String[] args) {
        Button button = new Button();
        button.setOnClickListener(() -> System.out.println("Button was clicked!"));
        System.out.println("Clicking the button...");
        button.click();
    }
}