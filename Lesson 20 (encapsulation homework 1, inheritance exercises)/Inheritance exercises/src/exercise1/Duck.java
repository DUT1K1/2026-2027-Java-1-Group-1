package exercise1;

public class Duck extends Animal {
    public String beakColor = "Yellow";

    public void swim() {
        System.out.println("Swim");
    }

    public void quack() {
        System.out.println("Quack");
    }

    @Override
    public boolean isMammal() {
        return false;
    }
}
