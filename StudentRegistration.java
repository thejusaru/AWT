import java.awt.*;
import java.awt.event.*;

public class StudentRegistration implements ActionListener {

    Frame f = new Frame("Student Registration Form");

    Label name, department,gender;

    TextField tname;

    Button submit;

    Choice ch;

    CheckboxGroup cg;

    Checkbox male, female;

    Checkbox check;

    StudentRegistration() { 

        name = new Label("Name:");
        tname = new TextField();

        department = new Label("Department:");

        ch = new Choice();
        ch.add("CSE");
        ch.add("ECE");
        ch.add("EEE");
        ch.add("MECH");
        ch.add("IT");
        ch.add("AI&DS");

        gender  = new Label("Gender:");   
        cg = new CheckboxGroup();
        male = new Checkbox("Male", cg, false);
        female = new Checkbox("Female", cg, false);

        name.setBounds(50, 100, 100, 30);
        department.setBounds(50, 150, 100, 30);
        gender.setBounds(50, 200, 100, 30); 

        tname.setBounds(150, 100, 200, 30);
        ch.setBounds(150, 150, 200, 30);
        male.setBounds(150, 200, 80, 30);
        female.setBounds(230, 200, 80, 30); 

        check = new Checkbox("I accept the terms and conditions.");
        check.setBounds(50, 230, 300, 30);

        MenuBar mb = new MenuBar();
        Menu file = new Menu("File");
        MenuItem new1 = new MenuItem("New");
        MenuItem new2 = new MenuItem("Exit");

        submit = new Button("Submit");
        submit.setBounds(150, 250, 80, 30);
        
        file.add(new1);
        file.add(new2); 
        f.setMenuBar(mb);  
        f.add(name);
        f.add(tname);
        f.add(department);
        f.add(ch);
        f.add(gender);
        f.add(male);
        f.add(check);
        f.add(female);
        f.add(submit);

        f.setLayout(null);
        f.setSize(500,400);
        f.setVisible(true);
        
        submit.addActionListener(this);
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                f.dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        System.out.println("Registration Form Submitted");
        System.out.println("Registration details are as follows:");
        System.out.println("---------------------------------------");
        System.out.println("Name: " + tname.getText());
        System.out.println("Department: " + ch.getSelectedItem());
        System.out.println("Gender     : " + cg.getSelectedCheckbox().getLabel());
        System.out.println("Accepted   : " + check.getState());
        System.out.println("---------------------------------------");

    }

    public static void main(String[] args){
        new StudentRegistration();
    }

}
