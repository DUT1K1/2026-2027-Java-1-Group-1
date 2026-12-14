public class Vehicle {
    int passengers;
    int topSpeed;

    public Vehicle(int passengers, int topSpeed) {
        this.passengers = passengers;
        this.topSpeed = topSpeed;
    }

    public void go() {
        System.out.println("Vehicle is going!");
    }

    public void stop() {
        System.out.println("Vehicle is stopping!");
    }
}
