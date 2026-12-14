package exercise2;

public class Airplane extends Vehicle {
    private float wingspan;
    private int capacity;

    public Airplane(String name, float wingspan, int capacity) {
        super(name);
        this.wingspan = wingspan;
        this.capacity = capacity;
    }

    private void landingGear(boolean set) {
        System.out.println("Landing gear: " + set);
    }

    @Override
    public float move(float distance) {
        System.out.println("Plane is moving!");
        return super.move(distance);
    }

    @Override
    public String describe() {
        return "Airplane{" +
                "wingspan=" + wingspan +
                ", capacity=" + capacity +
                ", speed=" + speed +
                ", name=" + getName() +
                '}';
    }
}
