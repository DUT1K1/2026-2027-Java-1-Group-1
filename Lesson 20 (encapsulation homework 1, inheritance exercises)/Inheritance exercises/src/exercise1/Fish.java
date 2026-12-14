package exercise1;

public class Fish extends Animal {
    private int sizeInFt;
    private boolean canEat;

    private void swim() {
        System.out.println("Swim");
    }

    @Override
    public boolean isMammal() {
        return false;
    }
}
