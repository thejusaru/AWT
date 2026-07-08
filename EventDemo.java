import java.awt.*;
import java.awt.event.*;

public class EventDemo implements ActionListener{

    Frame f;
    Button b;

    EventDemo(){

        f=new Frame();
        b=new Button("Click");

        b.setBounds(100,100,80,40);
        b.addActionListener(this);

        f.add(b);
        f.setLayout(null);
        f.setSize(300,300);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        System.out.println("Button Clicked");
    }

    public static void main(String args[]){
        new EventDemo();
    }
}
