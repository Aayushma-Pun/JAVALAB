abstract class Human {   // Abstraction
    abstract void sound();
}
// Inheritance
class Name extends Human {
    private String name;  // Encapsulation
    // Setter
    void setName(String name) {
        this.name = name;
    }
    // Getter
    String getName() {
        return name;
    }
    // Polymorphism
    void sound() {
        System.out.println("Human talk English");
    }
}
public class Lab3 {
    public static void main(String[] args) {
        Name a = new Name();
        // Encapsulation
        a.setName("Aayushma");
        System.out.println("Name: " + a.getName());
        // Polymorphism + Inheritance
        a.sound();
    }
}