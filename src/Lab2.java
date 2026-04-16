import java.io.*;

class Student implements Serializable {
    int id;
    String name;
    int age;
    Student(int i, String n, int a) {
        id = i;
        name = n;
        age=a;
    }
}
public class Lab2 {
    public static void main(String[] args) {
        Student s = new Student(1, "Aayushma Pun",22);
        try {
            // Save object
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream("file.txt"));
            out.writeObject(s);
            out.close();

            // Read object
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream("file.txt"));
            Student s2 = (Student) in.readObject();
            in.close();

            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);
            System.out.println("Age: " + s2.age);
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}