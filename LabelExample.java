import java.awt.*;

public class LabelExample {
    public static void main(String args[]) {

        Frame f = new Frame("My First Window");
        Label l = new Label("Hello, AWT!");
        l.setBounds(20, 100, 300, 30);
        f.add(l);


        f.setSize(400,300);
        f.setVisible(true);
    }
}
