public class Car {
    String make;
    String model;
    int year;
    String licensePlateNumber;

    public void printInfo() {
        System.out.println("Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", licensePlateNumber='" + licensePlateNumber + '\'' +
                '}');
    }
}
