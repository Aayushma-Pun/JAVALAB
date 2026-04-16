import java.sql.*;
import java.util.Scanner;

public class CRUD {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        connectDB();

        while (true) {
            System.out.println("\n===== CONTACT DIRECTORY =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addContact();
                case 2 -> viewContacts();
                case 3 -> updateContact();
                case 4 -> deleteContact();
                case 5 -> System.exit(0);
            }
        }
    }

    static void connectDB() {
        try {
            Class.forName("org.sqlite.JDBC");

            con = DriverManager.getConnection("jdbc:sqlite:contacts.db");

            Statement st = con.createStatement();

            st.execute("CREATE TABLE IF NOT EXISTS contacts (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "email TEXT UNIQUE," +
                    "mobile TEXT UNIQUE)");

            System.out.println("SQLite Database Connected!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addContact() {
        try {
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Mobile: ");
            String mobile = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO contacts(name, email, mobile) VALUES (?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, mobile);

            ps.executeUpdate();

            System.out.println("Contact Added Successfully!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(" Duplicate email or mobile not allowed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewContacts() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM contacts");

            System.out.println("\nID | Name | Email | Mobile");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("mobile")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updateContact() {
        try {
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Name: ");
            String name = sc.nextLine();

            System.out.print("New Email: ");
            String email = sc.nextLine();

            System.out.print("New Mobile: ");
            String mobile = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE contacts SET name=?, email=?, mobile=? WHERE id=?"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, mobile);
            ps.setInt(4, id);

            ps.executeUpdate();

            System.out.println("Contact Updated!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(" Duplicate email or mobile not allowed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteContact() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM contacts WHERE id=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Contact Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}