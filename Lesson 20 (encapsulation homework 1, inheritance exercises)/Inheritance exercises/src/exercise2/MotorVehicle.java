package exercise2;

public class MotorVehicle extends Vehicle {
    protected int numberOfWheels;
    protected float engineVolume;

    protected MotorVehicle(String name, int numberOfWheels) {
        super(name);
        this.numberOfWheels = numberOfWheels;
    }

    public String honkHorn() {
        return "Beep Beep!";
    }
}
