import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Lab6 extends JFrame {

    JLabel label,title;

    public Lab6() {

        setTitle("Mouse Event Tracker");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        title=new JLabel("Mouse Event Tracker");
        title.setBounds(80,20,200,50);
        add(title);
        label = new JLabel("Click anywhere inside the window");
        label.setBounds(80, 50, 300, 30);
        add(label);

        // PANEL FOR MOUSE LISTENING
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 400, 300);
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setLayout(null);

        add(panel);

        // MOUSE LISTENER
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                label.setText("Mouse Clicked at X: " + x + "  Y: " + y);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Lab6();
    }
}