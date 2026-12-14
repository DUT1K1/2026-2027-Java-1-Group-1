public class Car extends Vehicle {
    String color;
    String make;

    public Car(int passengers, int topSpeed, String color, String make) {
        super(passengers, topSpeed);
        this.color  = color;
        this.make = make;
    }
}
