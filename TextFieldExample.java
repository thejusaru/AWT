import java.awt.*;

public class TextFieldExample {
    public static void main(String[] argsStrings) {
        Frame f = new Frame("My First Window");
        TextField t = new TextField("Hello, AWT!");
        
        t.setBounds(20, 100, 300, 30);
        
        f.add(t);
        f.setSize(400,300);
        f.setVisible(true);
    }
}
