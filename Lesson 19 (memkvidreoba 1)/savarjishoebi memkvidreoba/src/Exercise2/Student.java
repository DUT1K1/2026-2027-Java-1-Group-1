package Exercise2;

public class Student extends Person {
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + getAge());
    }
}
