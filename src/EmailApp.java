import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmailApp extends JFrame {

    JTextField toField, subjectField;
    JTextArea messageArea;
    JButton sendBtn;
    JTable table;
    DefaultTableModel model;
    Connection con;

    public EmailApp() {

        setTitle("Email App");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(null);

        JLabel title=new JLabel("EMAIL APP");
        title.setBounds(150,10,80,20);
        add(title);

        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(20, 30, 80, 20);
        add(toLabel);

        toField = new JTextField();
        toField.setBounds(100, 30, 200, 20);
        add(toField);

        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setBounds(20, 50, 80, 20);
        add(subjectLabel);

        subjectField = new JTextField();
        subjectField.setBounds(100, 50, 200, 20);
        add(subjectField);

        JLabel msgLabel = new JLabel("Message:");
        msgLabel.setBounds(20, 80, 80, 20);
        add(msgLabel);

        messageArea = new JTextArea();
        JScrollPane msgScroll = new JScrollPane(messageArea);
        msgScroll.setBounds(100, 80, 200, 60);
        add(msgScroll);

        sendBtn = new JButton("Send Email");
        sendBtn.setBounds(250, 150, 100, 25);
        add(sendBtn);

        model = new DefaultTableModel(new String[]{"Recipient", "Subject", "Message"}, 0);
        table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(20, 200, 550, 230);
        add(tableScroll);
        connectDB();
        sendBtn.addActionListener(e -> sendEmail());
        loadEmails();
        setVisible(true);
    }
    void connectDB() {
        try {
            Class.forName("org.sqlite.JDBC"); // 🔥 FORCE LOAD DRIVER
            con = DriverManager.getConnection("jdbc:sqlite:emails.db");
            Statement st = con.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS emails (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "recipient TEXT, subject TEXT, message TEXT)");

            System.out.println("Database Connected");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void sendEmail() {
        try {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO emails(recipient, subject, message) VALUES (?, ?, ?)");
            ps.setString(1, toField.getText());
            ps.setString(2, subjectField.getText());
            ps.setString(3, messageArea.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Saved!");
            loadEmails();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    void loadEmails() {
        try {
            model.setRowCount(0);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM emails");
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("recipient"),
                        rs.getString("subject"),
                        rs.getString("message")
                });
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        new EmailApp();
    }
}