package exercise2;

public class Car extends MotorVehicle {
    private int numDoors;

    public Car(String name, int numberOfWheels, int numDoors) {
        super(name, numberOfWheels);
        this.numDoors = numDoors;
    }

    @Override
    public String describe() {
        return super.describe();
    }

    @Override
    public String honkHorn() {
        return super.honkHorn();
    }
}
