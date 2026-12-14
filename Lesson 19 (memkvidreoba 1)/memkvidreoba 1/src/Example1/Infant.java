package Example1;

public class Infant extends Baby {
    void eat() {
        System.out.println("Example1.Infant is eating!");
    }

    void testMethod() {
        eat();
        super.eat();
    }
}
