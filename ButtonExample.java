import java.awt.*;

public class ButtonExample {
    public static void main(String args[]) {

        Frame f = new Frame("My First Window");
        Button b = new Button("Click Me!");
        
        b.setBounds(50, 100, 80, 30);
        
        f.add(b);
        f.setSize(400,300);
        f.setVisible(true);
    }
}
