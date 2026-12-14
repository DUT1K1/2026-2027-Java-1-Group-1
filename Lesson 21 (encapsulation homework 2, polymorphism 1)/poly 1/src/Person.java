import javax.print.DocFlavor;

public class Person {
    public void eat() {
        System.out.println("Person is eating");
    }

    public void eat(int x) {
        for (int i = 0; i < x; i++) {
            System.out.println("Person is eating");
        }
    }
}
