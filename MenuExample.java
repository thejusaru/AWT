import java.awt.*;

public class MenuExample {
    public static void main(String[] args) {

        Frame f = new Frame("Menu Example");

        MenuBar mb = new MenuBar();

        Menu file = new Menu("File");

        MenuItem open = new MenuItem("Open");
        MenuItem save = new MenuItem("Save");
        MenuItem exit = new MenuItem("Exit");

        file.add(open);
        file.add(save);
        file.add(exit);

        mb.add(file);

        f.setMenuBar(mb);

        f.setSize(400,300);
        f.setVisible(true);
    }
}
