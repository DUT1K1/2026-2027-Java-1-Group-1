package exercise2;

public class Truck extends MotorVehicle {
    private float horsePower;

    protected Truck(String name, int numberOfWheels,float horsePower ) {
        super(name, numberOfWheels);
        this.horsePower = horsePower;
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
