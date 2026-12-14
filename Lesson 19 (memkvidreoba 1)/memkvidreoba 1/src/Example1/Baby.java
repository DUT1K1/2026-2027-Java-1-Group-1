package Example1;

public class Baby extends Person {
    void cry() {
        System.out.println("Example1.Baby is crying!");
    }

    void eat() {
        System.out.println("Example1.Baby is eating!");
    }

    void howMyParentEats() {
        super.eat();
    }
}
