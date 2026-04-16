import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab5 extends JFrame {
    JLabel label,title;
    JButton btn;
    int count = 0;
    public Lab5() {
        setTitle("Dynamic UI Example");
        setSize(200, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        title=new JLabel("Lab 5 Aayushma Pun");
        title.setBounds(100,25,200,25);
        add(title);
        label = new JLabel("Button not clicked yet");
        label.setBounds(100, 50, 200, 30);
        add(label);
        btn = new JButton("Click Me");
        btn.setBounds(100, 100, 120, 30);
        add(btn);
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                count++;
                label.setText("Clicked: " + count + " times");
                if (count % 2 == 0) {
                    label.setForeground(Color.BLUE);
                } else {
                    label.setForeground(Color.RED);
                }
            }
        });

        setVisible(true);
    }
    public static void main(String[] args) {
        new Lab5();
    }
}