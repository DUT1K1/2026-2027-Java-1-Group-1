package Example1;

public class Person {
    String name;
    String lastName;
    String idNum;
    int age;

    void eat() {
        System.out.println("Example1.Person is eating!");
    }

    void walk() {
        System.out.println("Example1.Person is walking!");
    }

    @Override
    public String toString() {
        return "Example1.Person{" +
                "name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", idNum='" + idNum + '\'' +
                ", age=" + age +
                '}';
    }
}
