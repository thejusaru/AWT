import java.awt.*;
import java.awt.event.*;

public class LoginDemo implements ActionListener {

    Frame f = new Frame("Login");

    Label l1 = new Label("Username");
    Label l2 = new Label("Password");

    TextField t1 = new TextField();
    TextField t2 = new TextField();

    Button b = new Button("Login");

    LoginDemo() {

        l1.setBounds(50,60,80,30);
        l2.setBounds(50,100,80,30);

        t1.setBounds(150,60,100,30);
        t2.setBounds(150,100,100,30);

        t2.setEchoChar('*');

        b.setBounds(100,160,80,30);

        b.addActionListener(this);

        f.add(l1);
        f.add(l2);
        f.add(t1);
        f.add(t2);
        f.add(b);

        f.setLayout(null);
        f.setSize(350,250);
        f.setVisible(true);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        System.out.println("Login Button Pressed");
    }

    public static void main(String args[]) {
        new LoginDemo();
    }
}